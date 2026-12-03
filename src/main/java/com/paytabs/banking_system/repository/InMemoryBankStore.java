package com.paytabs.banking_system.repository;

import com.paytabs.banking_system.model.BankCard;
import com.paytabs.banking_system.model.TransactionLog;
import com.paytabs.banking_system.security.PinHasher;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class InMemoryBankStore {

    private final Map<String, BankCard> cards =
            new ConcurrentHashMap<>();

    private final List<TransactionLog> transactions =
            new CopyOnWriteArrayList<>();

    public InMemoryBankStore() {

        String cardHash =
                PinHasher.hash("4111111111111111");

        String pinHash =
                PinHasher.hash("1234");

        BankCard card = new BankCard(
                cardHash,
                pinHash,
                "Test Customer",
                5000.00
        );

        cards.put(cardHash, card);
    }

    public BankCard findCard(String cardHash) {
        return cards.get(cardHash);
    }

    public void recordTransaction(
            String cardNumber,
            String type,
            double amount,
            String status,
            String message) {

        String maskedCard = "****";

        if (cardNumber != null && cardNumber.length() >= 4) {
            maskedCard = "************" +
                    cardNumber.substring(cardNumber.length() - 4);
        }

        TransactionLog log = new TransactionLog(
                UUID.randomUUID().toString(),
                maskedCard,
                type,
                amount,
                status,
                message
        );

        transactions.add(log);
    
    }
    public List<TransactionLog> getAllTransactions() {
    return List.copyOf(transactions);
}
}