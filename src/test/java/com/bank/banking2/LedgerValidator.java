package com.bank.banking2;

import java.math.BigDecimal;
import java.util.List;

public class LedgerValidator {

    public static void validateBalanced(List<LedgerEntry> entries) {

        BigDecimal debitTotal = BigDecimal.ZERO;
        BigDecimal creditTotal = BigDecimal.ZERO;

        for (LedgerEntry entry : entries) {
            if (entry.getType().equals("DEBIT")) {
                debitTotal = debitTotal.add(entry.getAmount());
            } else {
                creditTotal = creditTotal.add(entry.getAmount());
            }
        }

        if (debitTotal.compareTo(creditTotal) != 0) {
            throw new RuntimeException(
                    "Ledger imbalance detected! Debit="
                            + debitTotal + " Credit=" + creditTotal
            );
        }
    }
}