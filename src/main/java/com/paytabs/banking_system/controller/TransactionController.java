package com.paytabs.banking_system.controller;

import com.paytabs.banking_system.model.TransactionRequest;
import com.paytabs.banking_system.model.TransactionResponse;
import com.paytabs.banking_system.service.BankingService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transaction")
public class TransactionController {

    private final BankingService bankingService;

    public TransactionController(BankingService bankingService) {
        this.bankingService = bankingService;
    }

    @PostMapping
    public TransactionResponse handleTransaction(
            @RequestBody TransactionRequest request) {

        // Validate required fields
        if (request.getCard_number() == null ||
            request.getCard_number().isBlank() ||
            request.getPin() == null ||
            request.getPin().isBlank()) {

            return new TransactionResponse(
                    false, "Card number and PIN are required", 0
            );
        }

        // Validate amount
        if (request.getAmount() <= 0 ||
            !Double.isFinite(request.getAmount())) {

            return new TransactionResponse(
                    false, "Amount must be positive", 0
            );
        }

        // Validate transaction type
        if (request.getType() == null ||
            (!request.getType().equalsIgnoreCase("withdraw") &&
             !request.getType().equalsIgnoreCase("topup"))) {

            return new TransactionResponse(
                    false, "Invalid transaction type", 0
            );
        }

        // Validate card range
        if (!request.getCard_number().startsWith("4")) {

            return new TransactionResponse(
                    false, "Card range not supported", 0
            );
        }

        // Route transaction to System 2
        return bankingService.process(request);
    }
}