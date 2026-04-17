package com.bank.system.service;

import com.bank.system.model.Account;
import com.bank.system.model.FraudAlert;
import com.bank.system.model.Transaction;
import com.bank.system.repository.FraudAlertRepository;
import com.bank.system.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class FraudDetectionService {
    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private FraudAlertRepository fraudAlertRepository;

    private static final BigDecimal FLAG_AMOUNT = new BigDecimal("10000");

    public boolean checkFraud(Transaction transaction) {
        boolean flagged = false;

        // Rule 1: Amount Check
        if (transaction.getAmount().compareTo(FLAG_AMOUNT) > 0) {
            createAlert(transaction, "High Amount Transaction (>10,000)", "HIGH");
            flagged = true;
        }

        // Rule 2: Velocity Check (More than 5 tx in 10 mins)
        Account source = transaction.getSourceAccount();
        if (source != null) {
            LocalDateTime tenMinsAgo = LocalDateTime.now().minusMinutes(10);
            List<Transaction> recentTransactions = transactionRepository.findBySourceAccountAndCreatedAtAfter(source, tenMinsAgo);
            if (recentTransactions.size() >= 5) {
                createAlert(transaction, "Velocity Check Violated (>5 tx in 10 mins)", "MEDIUM");
                flagged = true;
            }
        }

        return flagged;
    }

    private void createAlert(Transaction transaction, String rule, String level) {
        FraudAlert alert = FraudAlert.builder()
                .transaction(transaction)
                .ruleViolated(rule)
                .alertLevel(level)
                .isResolved(false)
                .build();
        fraudAlertRepository.save(alert);
    }
}
