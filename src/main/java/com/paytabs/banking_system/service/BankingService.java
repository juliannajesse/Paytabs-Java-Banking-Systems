package com.paytabs.banking_system.service;

import com.paytabs.banking_system.model.*;
import com.paytabs.banking_system.repository.InMemoryBankStore;
import com.paytabs.banking_system.security.PinHasher;

import org.springframework.stereotype.Service;

@Service
public class BankingService {

    private final InMemoryBankStore store;

    public BankingService(InMemoryBankStore store) {
        this.store = store;
    }

    public TransactionResponse process(TransactionRequest request) {

        String cardNumber = request.getCard_number();
        String type = request.getType();
        double amount = request.getAmount();

        // Validate card
        if (cardNumber == null || cardNumber.isBlank()) {
            return record(cardNumber, type, amount,
                    "DECLINED", "Invalid card number", 0);
        }

        String cardHash = PinHasher.hash(cardNumber);

        BankCard card = store.findCard(cardHash);

        if (card == null) {
            return record(cardNumber, type, amount,
                    "DECLINED", "Invalid card", 0);
        }

        // Validate PIN
        if (request.getPin() == null ||
                !card.getPinHash().equals(
                        PinHasher.hash(request.getPin()))) {

            return record(cardNumber, type, amount,
                    "DECLINED", "Invalid PIN", card.getBalance());
        }

        // Validate amount
        if (amount <= 0 || !Double.isFinite(amount)) {
            return record(cardNumber, type, amount,
                    "DECLINED", "Amount must be positive",
                    card.getBalance());
        }

        // Withdrawal
        if ("withdraw".equalsIgnoreCase(type)) {

            if (card.getBalance() < amount) {
                return record(cardNumber, type, amount,
                        "DECLINED", "Insufficient balance",
                        card.getBalance());
            }

            card.setBalance(card.getBalance() - amount);

            return record(cardNumber, type, amount,
                    "SUCCESS", "Withdrawal successful",
                    card.getBalance());
        }

        // Top-up
        if ("topup".equalsIgnoreCase(type)) {

            card.setBalance(card.getBalance() + amount);

            return record(cardNumber, type, amount,
                    "SUCCESS", "Top-up successful",
                    card.getBalance());
        }

        return record(cardNumber, type, amount,
                "DECLINED", "Invalid transaction type",
                card.getBalance());
    }

    private TransactionResponse record(
            String cardNumber,
            String type,
            double amount,
            String status,
            String message,
            double balance) {

        store.recordTransaction(
                cardNumber,
                type,
                amount,
                status,
                message
        );

        return new TransactionResponse(
                status.equals("SUCCESS"),
                message,
                balance
        );
    }
}