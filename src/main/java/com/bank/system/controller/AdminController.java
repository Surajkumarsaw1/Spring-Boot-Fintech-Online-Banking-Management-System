package com.bank.system.controller;

import com.bank.system.model.FraudAlert;
import com.bank.system.model.Transaction;
import com.bank.system.model.TransactionStatus;
import com.bank.system.model.User;
import com.bank.system.repository.FraudAlertRepository;
import com.bank.system.repository.TransactionRepository;
import com.bank.system.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private FraudAlertRepository fraudAlertRepository;

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userRepository.findAll());
    }

    @GetMapping("/transactions")
    public ResponseEntity<List<Transaction>> getAllTransactions() {
        return ResponseEntity.ok(transactionRepository.findAll());
    }

    @GetMapping("/fraud-alerts")
    public ResponseEntity<List<FraudAlert>> getFraudAlerts() {
        return ResponseEntity.ok(fraudAlertRepository.findByIsResolved(false));
    }

    @PostMapping("/fraud-alerts/{id}/resolve")
    public ResponseEntity<?> resolveFraudAlert(@PathVariable Long id) {
        FraudAlert alert = fraudAlertRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alert not found"));
        alert.setResolved(true);
        fraudAlertRepository.save(alert);
        return ResponseEntity.ok("Alert resolved");
    }

    @PostMapping("/transactions/{id}/flag")
    public ResponseEntity<?> manualFlagTransaction(@PathVariable Long id) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
        transaction.setStatus(TransactionStatus.FLAGGED);
        transactionRepository.save(transaction);
        return ResponseEntity.ok("Transaction flagged manually");
    }

    @PostMapping("/users/{id}/deactivate")
    public ResponseEntity<?> deactivateUser(@PathVariable Long id) {
        userRepository.deleteById(id); // Soft delete handled by @SQLDelete
        return ResponseEntity.ok("User deactivated");
    }
}
