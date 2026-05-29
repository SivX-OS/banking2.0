package com.bank.banking2;

import java.math.BigDecimal;

public class StatementPrinter {

    public static void print(AccountStatement statement) {

        System.out.println("=================================");
        System.out.println("Account Statement");
        System.out.println("Account: " + statement.getAccountId());
        System.out.println("Opening Balance: " + statement.getOpeningBalance());
        System.out.println("---------------------------------");

        BigDecimal running = statement.getOpeningBalance();

        for (LedgerEntry entry : statement.getEntries()) {

            if (entry.getType().equals("CREDIT")) {
                running = running.add(entry.getAmount());
            } else {
                running = running.subtract(entry.getAmount());
            }

            System.out.println(
                    entry.getTimestamp().toString()
                            + " | "
                            + entry.getType()
                            + " | "
                            + entry.getAmount()
                            + " | Balance: "
                            + running
            );
        }

        System.out.println("---------------------------------");
        System.out.println("Closing Balance: " + statement.getClosingBalance());
        System.out.println("=================================");
    }
}