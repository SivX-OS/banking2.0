package com.bank.banking2.repository;

import com.bank.banking2.LedgerEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LedgerEntryRepository
        extends JpaRepository<LedgerEntry, String> {
}