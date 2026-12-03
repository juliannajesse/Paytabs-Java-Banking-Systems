package com.paytabs.banking_system.controller;

import com.paytabs.banking_system.model.*;
import com.paytabs.banking_system.service.BankingService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/process")
public class ProcessingController {

    private final BankingService bankingService;

    public ProcessingController(BankingService bankingService) {
        this.bankingService = bankingService;
    }

    @PostMapping
    public TransactionResponse processTransaction(
            @RequestBody TransactionRequest request) {

        return bankingService.process(request);
    }
}