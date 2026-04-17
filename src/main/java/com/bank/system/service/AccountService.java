package com.bank.system.service;

import com.bank.system.model.Account;
import com.bank.system.model.AccountType;
import com.bank.system.model.User;
import com.bank.system.payload.dto.AccountDto;
import com.bank.system.repository.AccountRepository;
import com.bank.system.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountService {
    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private UserRepository userRepository;

    private static final SecureRandom random = new SecureRandom();

    @Transactional
    public AccountDto createAccount(Long userId, AccountType type) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String accountNumber = generateAccountNumber(type);
        
        Account account = Account.builder()
                .accountNumber(accountNumber)
                .accountType(type)
                .balance(BigDecimal.ZERO)
                .user(user)
                .isActive(true)
                .build();

        Account saved = accountRepository.save(account);
        return mapToDto(saved);
    }

    public List<AccountDto> getUserAccounts(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return accountRepository.findByUser(user).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private String generateAccountNumber(AccountType type) {
        String prefix = type == AccountType.SAVINGS ? "SAV-" : "CHK-";
        String number;
        do {
            long rand = 1000000000L + (long)(random.nextDouble() * 9000000000L);
            number = prefix + rand;
        } while (accountRepository.existsByAccountNumber(number));
        return number;
    }

    private AccountDto mapToDto(Account account) {
        return AccountDto.builder()
                .id(account.getId())
                .accountNumber(account.getAccountNumber())
                .accountType(account.getAccountType())
                .balance(account.getBalance())
                .build();
    }
}
