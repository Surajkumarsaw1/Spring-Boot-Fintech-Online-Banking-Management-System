package com.bank.system.repository;

import com.bank.system.model.Account;
import com.bank.system.model.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    Page<Transaction> findBySourceAccount(Account sourceAccount, Pageable pageable);
    List<Transaction> findBySourceAccountAndCreatedAtAfter(Account sourceAccount, LocalDateTime createdAt);
    Optional<Transaction> findByTransactionId(String transactionId);
}
