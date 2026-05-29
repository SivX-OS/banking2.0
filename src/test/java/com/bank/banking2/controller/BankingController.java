package com.bank.banking2.controller;

import com.bank.banking2.Account;
import com.bank.banking2.AccountStatement;
import com.bank.banking2.BankEngine;
import com.bank.banking2.dto.AccountResponse;
import com.bank.banking2.dto.CreateAccountRequest;
import com.bank.banking2.dto.DepositRequest;
import com.bank.banking2.dto.TransferRequest;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/bank")
public class BankingController {

    private final BankEngine bank;

    public BankingController(BankEngine bank) {
        this.bank = bank;
    }

    @PostMapping("/accounts")
    public AccountResponse createAccount(@RequestBody CreateAccountRequest request) {
        return new AccountResponse(bank.createAccount(request.getOwnerName()));
    }

    @GetMapping("/balance/{accountId}")
    public BigDecimal getBalance(@PathVariable String accountId) {
        return bank.getAccountPublic(accountId).getBalance();
    }

//    @PostMapping("/create")
//    public Object create(@RequestBody CreateAccountRequest request) {
//        return bank.createAccount(request.getOwnerName());
//    }

//    @PostMapping("/accounts")
//    public Account createAccount(@RequestBody CreateAccountRequest request) {
//        return bank.createAccount(request.ownerName);
//    }

    @PostMapping("/deposit")
    public String deposit(@RequestBody DepositRequest request) {

        bank.deposit(request.accountId, request.amount);

        return "Deposit successful";
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestBody DepositRequest request) {

        bank.withdraw(request.accountId, request.amount);

        return "Withdraw successful";
    }

    @PostMapping("/transfer")
    public String transfer(@RequestBody TransferRequest request) {

        bank.transfer(request.fromId, request.toId, request.amount);

        return "Transfer successful";
    }

    @GetMapping("/statement/{accountId}")
    public AccountStatement statement(@PathVariable String accountId) {
        return bank.getStatement(accountId);
    }
}