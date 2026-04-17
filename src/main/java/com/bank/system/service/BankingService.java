package com.bank.system.service;

import com.bank.system.model.*;
import com.bank.system.payload.request.BillPaymentRequest;
import com.bank.system.payload.request.TransferRequest;
import com.bank.system.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class BankingService {
    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private BillerRepository billerRepository;

    @Autowired
    private FraudDetectionService fraudDetectionService;

    @Transactional
    public Transaction performTransfer(TransferRequest request, Long userId) {
        Account source = accountRepository.findByAccountNumber(request.getSourceAccountNumber())
                .orElseThrow(() -> new RuntimeException("Source account not found"));

        if (!source.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized: Account does not belong to user");
        }

        if (source.getBalance().compareTo(request.getAmount()) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        Transaction transaction = Transaction.builder()
                .transactionId(UUID.randomUUID().toString())
                .sourceAccount(source)
                .amount(request.getAmount())
                .description(request.getDescription())
                .status(TransactionStatus.PENDING)
                .build();

        if (request.getTransferType().equalsIgnoreCase("INTERNAL")) {
            Account destination = accountRepository.findByAccountNumber(request.getDestinationAccountNumber())
                    .orElseThrow(() -> new RuntimeException("Destination account not found"));
            
            source.setBalance(source.getBalance().subtract(request.getAmount()));
            destination.setBalance(destination.getBalance().add(request.getAmount()));
            
            transaction.setDestinationAccountId(destination.getId());
            transaction.setDestinationAccountNumber(destination.getAccountNumber());
            transaction.setTransactionType(TransactionType.TRANSFER);
            
            accountRepository.save(source);
            accountRepository.save(destination);
        } else {
            // Mock External Transfer
            source.setBalance(source.getBalance().subtract(request.getAmount()));
            transaction.setDestinationAccountNumber(request.getDestinationAccountNumber());
            transaction.setTransactionType(TransactionType.EXTERNAL_TRANSFER);
            accountRepository.save(source);
        }

        transaction.setStatus(TransactionStatus.SUCCESS);
        Transaction saved = transactionRepository.save(transaction);

        // Fraud Check
        if (fraudDetectionService.checkFraud(saved)) {
            saved.setStatus(TransactionStatus.FLAGGED);
            transactionRepository.save(saved);
        }

        return saved;
    }

    @Transactional
    public Transaction payBill(BillPaymentRequest request, Long userId) {
        Account source = accountRepository.findByAccountNumber(request.getSourceAccountNumber())
                .orElseThrow(() -> new RuntimeException("Source account not found"));

        if (!source.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized");
        }

        Biller biller = billerRepository.findByName(request.getBillerName())
                .orElseThrow(() -> new RuntimeException("Biller not found"));

        if (source.getBalance().compareTo(request.getAmount()) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        source.setBalance(source.getBalance().subtract(request.getAmount()));
        accountRepository.save(source);

        Transaction transaction = Transaction.builder()
                .transactionId(UUID.randomUUID().toString())
                .sourceAccount(source)
                .destinationAccountNumber(biller.getAccountNumber())
                .amount(request.getAmount())
                .transactionType(TransactionType.BILL_PAYMENT)
                .status(TransactionStatus.SUCCESS)
                .description("Bill payment to " + biller.getName())
                .build();

        Transaction saved = transactionRepository.save(transaction);
        fraudDetectionService.checkFraud(saved);
        
        return saved;
    }
}
