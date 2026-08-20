package org.example.examfinalpoo.service;

import lombok.AllArgsConstructor;
import org.example.examfinalpoo.model.Account;
import org.example.examfinalpoo.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class AccountService {
    private final AccountRepository accountRepository;


    public Optional<Account> getUserById(String id) {
        return accountRepository.findById(id);
    }
}
