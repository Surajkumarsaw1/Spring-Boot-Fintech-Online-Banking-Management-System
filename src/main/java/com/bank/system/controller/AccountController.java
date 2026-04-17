package com.bank.system.controller;

import com.bank.system.model.AccountType;
import com.bank.system.payload.dto.AccountDto;
import com.bank.system.security.services.UserDetailsImpl;
import com.bank.system.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {
    @Autowired
    private AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountDto> createAccount(@AuthenticationPrincipal UserDetailsImpl userDetails,
                                                   @RequestParam AccountType type) {
        return ResponseEntity.ok(accountService.createAccount(userDetails.getId(), type));
    }

    @GetMapping
    public ResponseEntity<List<AccountDto>> getMyAccounts(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        return ResponseEntity.ok(accountService.getUserAccounts(userDetails.getId()));
    }
}
