package com.bank.banking2;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class SimpleBehaviorAI implements AIRiskAnalyzer {

    private final Map<String, BigDecimal> avgWithdraw = new HashMap<>();

    @Override
    public int scoreWithdraw(String accountId, BigDecimal amount) {

        BigDecimal avg = avgWithdraw.getOrDefault(accountId, new BigDecimal("1000"));

        if (amount.compareTo(avg.multiply(new BigDecimal("5"))) > 0) {
            return 90; // suspicious
        }

        return 10; // safe
    }

    @Override
    public int scoreTransfer(String fromId, String toId, BigDecimal amount) {

        if (amount.compareTo(new BigDecimal("50000")) > 0) {
            return 80;
        }

        return 5;
    }
}