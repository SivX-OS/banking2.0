package com.bank.banking2;

import java.math.BigDecimal;

public interface AIRiskAnalyzer {

    int scoreWithdraw(String accountId, BigDecimal amount);

    int scoreTransfer(String fromId, String toId, BigDecimal amount);
}