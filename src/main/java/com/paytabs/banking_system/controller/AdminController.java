package com.paytabs.banking_system.controller;

import com.paytabs.banking_system.model.TransactionLog;
import com.paytabs.banking_system.repository.InMemoryBankStore;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final InMemoryBankStore store;

    public AdminController(InMemoryBankStore store) {
        this.store = store;
    }

    @GetMapping("/transactions")
    public List<TransactionLog> getTransactionHistory() {
        return store.getAllTransactions();
    }
}