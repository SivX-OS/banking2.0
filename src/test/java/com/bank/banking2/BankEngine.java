package com.bank.banking2;

import com.bank.banking2.repository.AccountRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;

@Service
@Transactional
public class BankEngine {

    private final AccountRepository accountRepository;

    private final List<Transaction> transactions =
            Collections.synchronizedList(new ArrayList<>());

    private final List<LedgerEntry> ledgerEntries =
            Collections.synchronizedList(new ArrayList<>());

    private final FraudDetectionEngine fraudEngine =
            new FraudDetectionEngine();

    private static final String BANK_ACCOUNT = "BANK_INTERNAL";

    public BankEngine(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    // =========================================
    // CREATE ACCOUNT
    // =========================================

    public Account createAccount(String ownerName) {

        Account account = new Account();

        account.setId(UUID.randomUUID().toString());
        account.setOwnerName(ownerName);
        account.setBalance(BigDecimal.ZERO);
        account.setCreatedAt(Instant.now());
        account.setStatus("ACTIVE");

        return accountRepository.save(account);
    }

    // =========================================
    // DEPOSIT
    // =========================================

    public void deposit(String accountId, BigDecimal amount) {

        validateAmount(amount);

        Account account = getAccount(accountId);

        BigDecimal newBalance =
                account.getBalance().add(amount);

        account.setBalance(newBalance);

        // optimistic version tracking
        account.incrementVersion();

        // SAVE TO DATABASE
        accountRepository.save(account);

        Transaction tx = new Transaction(
                UUID.randomUUID().toString(),
                TransactionType.DEPOSIT,
                amount,
                null,
                accountId,
                TransactionStatus.SUCCESS
        );

        transactions.add(tx);

        List<LedgerEntry> newEntries = new ArrayList<>();

        // BANK DEBIT
        newEntries.add(new LedgerEntry(
                UUID.randomUUID().toString(),
                tx.getId(),
                BANK_ACCOUNT,
                EntryType.DEBIT,
                amount,
                BigDecimal.ZERO
        ));

        // CUSTOMER CREDIT
        newEntries.add(new LedgerEntry(
                UUID.randomUUID().toString(),
                tx.getId(),
                accountId,
                EntryType.CREDIT,
                amount,
                newBalance
        ));

        LedgerValidator.validateBalanced(newEntries);

        ledgerEntries.addAll(newEntries);

        reconcile();
    }

    // =========================================
    // WITHDRAW
    // =========================================

    public void withdraw(String accountId, BigDecimal amount) {

        validateAmount(amount);

        fraudEngine.checkWithdraw(accountId, amount);

        Account account = getAccount(accountId);

        if (account.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient funds");
        }

        BigDecimal newBalance =
                account.getBalance().subtract(amount);

        account.setBalance(newBalance);

        account.incrementVersion();

        // SAVE TO DATABASE
        accountRepository.save(account);

        Transaction tx = new Transaction(
                UUID.randomUUID().toString(),
                TransactionType.WITHDRAW,
                amount,
                accountId,
                null,
                TransactionStatus.SUCCESS
        );

        transactions.add(tx);

        List<LedgerEntry> newEntries = new ArrayList<>();

        // CUSTOMER DEBIT
        newEntries.add(new LedgerEntry(
                UUID.randomUUID().toString(),
                tx.getId(),
                accountId,
                EntryType.DEBIT,
                amount,
                newBalance
        ));

        // BANK CREDIT
        newEntries.add(new LedgerEntry(
                UUID.randomUUID().toString(),
                tx.getId(),
                BANK_ACCOUNT,
                EntryType.CREDIT,
                amount,
                BigDecimal.ZERO
        ));

        LedgerValidator.validateBalanced(newEntries);

        ledgerEntries.addAll(newEntries);

        reconcile();
    }

    // =========================================
    // TRANSFER
    // =========================================

    public void transfer(String fromId,
                         String toId,
                         BigDecimal amount) {

        validateAmount(amount);

        if (fromId.equals(toId)) {
            throw new RuntimeException(
                    "Cannot transfer to same account"
            );
        }

        fraudEngine.checkTransfer(fromId, toId, amount);

        Account sender = getAccount(fromId);
        Account receiver = getAccount(toId);

        if (sender.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient funds");
        }

        BigDecimal senderNewBalance =
                sender.getBalance().subtract(amount);

        BigDecimal receiverNewBalance =
                receiver.getBalance().add(amount);

        sender.setBalance(senderNewBalance);
        receiver.setBalance(receiverNewBalance);

        sender.incrementVersion();
        receiver.incrementVersion();

        // SAVE BOTH ACCOUNTS
        accountRepository.save(sender);
        accountRepository.save(receiver);

        Transaction tx = new Transaction(
                UUID.randomUUID().toString(),
                TransactionType.TRANSFER,
                amount,
                fromId,
                toId,
                TransactionStatus.SUCCESS
        );

        transactions.add(tx);

        List<LedgerEntry> newEntries = new ArrayList<>();

        // SENDER DEBIT
        LedgerEntry debit = new LedgerEntry(
                UUID.randomUUID().toString(),
                tx.getId(),
                fromId,
                EntryType.DEBIT,
                amount,
                senderNewBalance
        );

        // RECEIVER CREDIT
        LedgerEntry credit = new LedgerEntry(
                UUID.randomUUID().toString(),
                tx.getId(),
                toId,
                EntryType.CREDIT,
                amount,
                receiverNewBalance
        );

        newEntries.add(debit);
        newEntries.add(credit);

        LedgerValidator.validateBalanced(newEntries);

        ledgerEntries.addAll(newEntries);

        reconcile();
    }

    // =========================================
    // ACCOUNT STATEMENT
    // =========================================

    public AccountStatement getStatement(String accountId) {

        return StatementGenerator.generate(
                accountId,
                ledgerEntries
        );
    }

    // =========================================
    // RECONCILIATION
    // =========================================

    public void reconcile() {

        /*
         DATABASE VERSION:
         reconciliation should eventually compare:

         1. account balances in database
         2. ledger totals

         For now we keep ledger validation only.
        */

        if (ledgerEntries.isEmpty()) {
            return;
        }

        BigDecimal credits = BigDecimal.ZERO;
        BigDecimal debits = BigDecimal.ZERO;

        for (LedgerEntry entry : ledgerEntries) {

            if (entry.getType().equals("CREDIT")) {
                credits = credits.add(entry.getAmount());
            }

            if (entry.getType().equals("DEBIT")) {
                debits = debits.add(entry.getAmount());
            }
        }

        if (credits.compareTo(debits) != 0) {
            throw new RuntimeException(
                    "Ledger reconciliation failed"
            );
        }
    }

    // =========================================
    // GET ACCOUNT
    // =========================================

    private Account getAccount(String id) {

        return accountRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Account not found"
                        ));
    }

    public Account getAccountPublic(String id) {
        return getAccount(id);
    }

    // =========================================
    // VALIDATION
    // =========================================

    private void validateAmount(BigDecimal amount) {

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new RuntimeException(
                    "Invalid amount"
            );
        }
    }
}