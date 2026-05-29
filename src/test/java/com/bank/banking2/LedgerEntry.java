package com.bank.banking2;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
public class LedgerEntry {

    @Id
    private String id;

    private String transactionId;

    private String accountId;

    private String type;

    private BigDecimal amount;

    private BigDecimal balanceAfter;

    private Instant createdAt;
    private Instant timestamp;

    // =========================================
    // EMPTY CONSTRUCTOR
    // =========================================

    public LedgerEntry() {
    }

    // =========================================
    // CONSTRUCTOR
    // =========================================

    public LedgerEntry(String id,
                       String transactionId,
                       String accountId,
                       EntryType type,
                       BigDecimal amount,
                       BigDecimal balanceAfter) {

        this.id = id;
        this.transactionId = transactionId;
        this.accountId = accountId;
        this.type = type.name();
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.createdAt = Instant.now();
    }

    // =========================================
    // GETTERS + SETTERS
    // =========================================

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getBalanceAfter() {
        return balanceAfter;
    }

    public void setBalanceAfter(BigDecimal balanceAfter) {
        this.balanceAfter = balanceAfter;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getTimestamp() {
        return timestamp;
    }
}