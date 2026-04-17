package com.bank.system.service;

import com.bank.system.model.Account;
import com.bank.system.model.AccountType;
import com.bank.system.model.User;
import com.bank.system.payload.dto.AccountDto;
import com.bank.system.repository.AccountRepository;
import com.bank.system.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class AccountServiceTest {
    @Mock
    private AccountRepository accountRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private AccountService accountService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createAccount_ShouldGenerateCorrectPrefix() {
        User user = new User();
        user.setId(1L);
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(accountRepository.existsByAccountNumber(anyString())).thenReturn(false);
        when(accountRepository.save(any(Account.class))).thenAnswer(i -> i.getArguments()[0]);

        AccountDto savings = accountService.createAccount(1L, AccountType.SAVINGS);
        assertTrue(savings.getAccountNumber().startsWith("SAV-"));

        AccountDto checking = accountService.createAccount(1L, AccountType.CHECKING);
        assertTrue(checking.getAccountNumber().startsWith("CHK-"));
    }
}
