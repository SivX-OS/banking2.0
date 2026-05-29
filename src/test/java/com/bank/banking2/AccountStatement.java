package com.bank.banking2;

import java.math.BigDecimal;
import java.util.List;

public class AccountStatement {

    private final String accountId;
    private final BigDecimal openingBalance;
    private final BigDecimal closingBalance;
    private final List<LedgerEntry> entries;

    public AccountStatement(
            String accountId,
            BigDecimal openingBalance,
            BigDecimal closingBalance,
            List<LedgerEntry> entries
    ) {
        this.accountId = accountId;
        this.openingBalance = openingBalance;
        this.closingBalance = closingBalance;
        this.entries = entries;
    }

    public String getAccountId() { return accountId; }
    public BigDecimal getOpeningBalance() { return openingBalance; }
    public BigDecimal getClosingBalance() { return closingBalance; }
    public List<LedgerEntry> getEntries() { return entries; }
}