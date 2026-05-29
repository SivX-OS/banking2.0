package com.bank.banking2;

import java.math.BigDecimal;
import java.util.*;

public class ReconciliationEngine {

    public static void reconcile(
            Map<String, Account> accounts,
            List<LedgerEntry> ledgerEntries
    ) {

        Map<String, BigDecimal> ledgerTotals = new HashMap<>();

        for (LedgerEntry entry : ledgerEntries) {

            ledgerTotals.putIfAbsent(entry.getAccountId(), BigDecimal.ZERO);

            BigDecimal current = ledgerTotals.get(entry.getAccountId());

            if (entry.getType().equals("CREDIT")) {
                current = current.add(entry.getAmount());
            } else {
                current = current.subtract(entry.getAmount());
            }

            ledgerTotals.put(entry.getAccountId(), current);
        }

        for (Account account : accounts.values()) {

            BigDecimal ledgerBalance =
                    ledgerTotals.getOrDefault(account.getId(), BigDecimal.ZERO);

            if (ledgerBalance.compareTo(account.getBalance()) != 0) {
                throw new RuntimeException(
                        "Reconciliation failed for account "
                                + account.getId()
                                + " Ledger=" + ledgerBalance
                                + " Balance=" + account.getBalance()
                );
            }
        }
    }
}