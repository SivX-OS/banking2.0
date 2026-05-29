package com.bank.banking2.dto;

import com.bank.banking2.Account;
import java.math.BigDecimal;

public class AccountResponse {

    public String id;
    public String ownerName;
    public BigDecimal balance;
    public String status;

    public AccountResponse(Account account) {
        this.id = account.getId();
        this.ownerName = account.getOwnerName();
        this.balance = account.getBalance();
        this.status = account.getStatus();
    }
}
