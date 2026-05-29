package com.bank.banking2;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
public class Transaction {

    @Id
    private String id;

    private String type;

    private BigDecimal amount;

    private String fromAccountId;

    private String toAccountId;

    private String status;

    private Instant createdAt;

    // =========================================
    // EMPTY CONSTRUCTOR
    // =========================================

    public Transaction() {
    }

    // =========================================
    // CONSTRUCTOR
    // =========================================

    public Transaction(String id,
                       TransactionType type,
                       BigDecimal amount,
                       String fromAccountId,
                       String toAccountId,
                       TransactionStatus status) {

        this.id = id;
        this.type = type.name();
        this.amount = amount;
        this.fromAccountId = fromAccountId;
        this.toAccountId = toAccountId;
        this.status = status.name();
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

    public String getFromAccountId() {
        return fromAccountId;
    }

    public void setFromAccountId(String fromAccountId) {
        this.fromAccountId = fromAccountId;
    }

    public String getToAccountId() {
        return toAccountId;
    }

    public void setToAccountId(String toAccountId) {
        this.toAccountId = toAccountId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}