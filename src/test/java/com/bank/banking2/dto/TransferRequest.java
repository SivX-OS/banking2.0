package com.bank.banking2.dto;

import java.math.BigDecimal;

public class TransferRequest {
    public String fromId;
    public String toId;
    public BigDecimal amount;
}