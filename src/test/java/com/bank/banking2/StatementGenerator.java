package com.bank.banking2;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class StatementGenerator {

    public static AccountStatement generate(
            String accountId,
            List<LedgerEntry> ledgerEntries
    ) {

        List<LedgerEntry> filtered = new ArrayList<>();

        for (LedgerEntry entry : ledgerEntries) {
            if (entry.getAccountId().equals(accountId)) {
                filtered.add(entry);
            }
        }

        BigDecimal running = BigDecimal.ZERO;
        BigDecimal opening = BigDecimal.ZERO;

        for (LedgerEntry entry : filtered) {

            if (entry.getType().equals("CREDIT")) {
                running = running.add(entry.getAmount());
            } else {
                running = running.subtract(entry.getAmount());
            }
        }

        BigDecimal closing = running;

        return new AccountStatement(
                accountId,
                opening,
                closing,
                filtered
        );
    }
}