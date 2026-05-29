package com.bank.banking2;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.concurrent.locks.ReentrantLock;

@Entity
public class Account {

    @Id
    private String id;

    private String ownerName;

    private BigDecimal balance;

    private Instant createdAt;

    private String status;

    private long version;

    @Transient
    private final ReentrantLock lock = new ReentrantLock();

    // =========================================
    // EMPTY CONSTRUCTOR (REQUIRED BY JPA)
    // =========================================

    public Account() {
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

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public long getVersion() {
        return version;
    }

    public void setVersion(long version) {
        this.version = version;
    }

    public void incrementVersion() {
        this.version++;
    }

    public ReentrantLock getLock() {
        return lock;
    }
}