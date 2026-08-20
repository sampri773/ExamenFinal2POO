package org.example.examfinalpoo.service;

import lombok.AllArgsConstructor;
import org.example.examfinalpoo.dto.TransactionRequest;
import org.example.examfinalpoo.model.Transaction;
import org.example.examfinalpoo.model.TransactionType;
import org.example.examfinalpoo.repository.AccountRepository;
import org.example.examfinalpoo.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    // GET /transactions?type=in|out
    public List<Transaction> getTransactions(TransactionType type) {
        if (type == null) {
            return transactionRepository.findAll();
        }
        return transactionRepository.findByType(type);
    }

    // GET /account/{id}/transactions
    public List<Transaction> getTransactionsByAccountId(String accountId) {
        ensureAccountExists(accountId);
        return transactionRepository.findByAccountId(accountId);
    }

    // POST /transaction
    public Transaction createTransaction(TransactionRequest request) {
        ensureAccountExists(request.getAccountId());

        Transaction transaction = new Transaction(
                UUID.randomUUID().toString(),
                Instant.now(),
                request.getTransactionType(),
                request.getAmount(),
                request.getReason()
        );

        return transactionRepository.save(request.getAccountId(), transaction);
    }

    // GET /account/{id}/balance
    public BigDecimal getBalance(String accountId) {
        ensureAccountExists(accountId);

        List<Transaction> transactions = transactionRepository.findByAccountId(accountId);

        return transactions.stream()
                .map(transaction -> transaction.getTransactionType() == TransactionType.IN
                        ? transaction.getAmount()
                        : transaction.getAmount().negate())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // Factorisation de la vérification d'existence du compte
    private void ensureAccountExists(String accountId) {
        accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Compte introuvable avec l'id : " + accountId));
    }
}