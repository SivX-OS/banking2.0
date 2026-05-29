package com.bank.banking2.repository;

import com.bank.banking2.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository
        extends JpaRepository<Transaction, String> {
}