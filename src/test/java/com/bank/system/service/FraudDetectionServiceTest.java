package com.bank.system.service;

import com.bank.system.model.Account;
import com.bank.system.model.Transaction;
import com.bank.system.repository.FraudAlertRepository;
import com.bank.system.repository.TransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class FraudDetectionServiceTest {
    @Mock
    private TransactionRepository transactionRepository;

    @Mock
    private FraudAlertRepository fraudAlertRepository;

    @InjectMocks
    private FraudDetectionService fraudDetectionService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void checkFraud_ShouldFlagHighAmount() {
        Transaction tx = new Transaction();
        tx.setAmount(new BigDecimal("10001"));
        
        boolean isFraud = fraudDetectionService.checkFraud(tx);
        
        assertTrue(isFraud);
        verify(fraudAlertRepository, times(1)).save(any());
    }
}
