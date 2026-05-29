package com.bank.banking2;

import java.math.BigDecimal;

public class FraudDetectionEngine {

    private final AIRiskAnalyzer ai = new SimpleBehaviorAI();
    private final VelocityTracker velocity = new VelocityTracker();

    public void checkWithdraw(String accountId, BigDecimal amount) {

        int risk = ai.scoreWithdraw(accountId, amount);
        int velocityScore = velocity.record(accountId);

        if (velocityScore > 5) {
            risk += 30;
        }

        evaluate("Withdraw", risk);
    }

    public void checkTransfer(String fromId, String toId, BigDecimal amount) {

        int risk = ai.scoreTransfer(fromId, toId, amount);
        int velocityScore = velocity.record(fromId);

        if (velocityScore > 5) {
            risk += 40;
        }

        evaluate("Transfer", risk);
    }

    private void evaluate(String type, int risk) {

        if (risk > 85) {
            throw new RuntimeException("AI Fraud Block: " + type + " risk = " + risk);
        }

        if (risk > 60) {
            System.out.println("⚠ AI Warning: suspicious " + type + " risk = " + risk);
        }
    }
}