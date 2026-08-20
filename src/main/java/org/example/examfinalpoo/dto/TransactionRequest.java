package org.example.examfinalpoo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import org.example.examfinalpoo.model.TransactionType;

@AllArgsConstructor
@Getter
@Setter
public class TransactionRequest {
    private String accountId;
    private TransactionType transactionType;
    private BigDecimal amount;
    private String reason;
}