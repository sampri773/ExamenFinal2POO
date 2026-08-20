package org.example.examfinalpoo.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@Getter
@Setter
public class Account {
    private String id;
    private AccountType accountType;
    List<Transaction> transactions;
}
