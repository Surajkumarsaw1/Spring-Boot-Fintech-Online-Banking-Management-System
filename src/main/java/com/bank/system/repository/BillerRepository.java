package com.bank.system.repository;

import com.bank.system.model.Biller;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BillerRepository extends JpaRepository<Biller, Integer> {
    Optional<Biller> findByName(String name);
}
