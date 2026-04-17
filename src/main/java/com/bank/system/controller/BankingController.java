package com.bank.system.controller;

import com.bank.system.model.Transaction;
import com.bank.system.payload.request.BillPaymentRequest;
import com.bank.system.payload.request.TransferRequest;
import com.bank.system.payload.response.MessageResponse;
import com.bank.system.security.services.UserDetailsImpl;
import com.bank.system.service.BankingService;
import com.bank.system.service.IdempotencyService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1")
public class BankingController {
    @Autowired
    private BankingService bankingService;

    @Autowired
    private IdempotencyService idempotencyService;

    @Autowired
    private ObjectMapper objectMapper;

    @PostMapping("/transfers")
    public ResponseEntity<?> transfer(@RequestHeader("Idempotency-Key") String idempotencyKey,
                                     @Valid @RequestBody TransferRequest request,
                                     @AuthenticationPrincipal UserDetailsImpl userDetails) {
        
        Optional<String> cachedResponse = idempotencyService.getResponse(idempotencyKey);
        if (cachedResponse.isPresent()) {
            return ResponseEntity.ok(cachedResponse.get());
        }

        try {
            Transaction transaction = bankingService.performTransfer(request, userDetails.getId());
            String responseBody = "Transaction successful: " + transaction.getTransactionId();
            idempotencyService.saveResponse(idempotencyKey, responseBody);
            return ResponseEntity.ok(new MessageResponse(responseBody));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
        }
    }

    @PostMapping("/bills/pay")
    public ResponseEntity<?> payBill(@Valid @RequestBody BillPaymentRequest request,
                                    @AuthenticationPrincipal UserDetailsImpl userDetails) {
        try {
            Transaction transaction = bankingService.payBill(request, userDetails.getId());
            return ResponseEntity.ok(new MessageResponse("Bill payment successful: " + transaction.getTransactionId()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
        }
    }
}
