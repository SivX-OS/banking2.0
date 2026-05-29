package com.bank.banking2.repository;

import com.bank.banking2.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, String> {
}