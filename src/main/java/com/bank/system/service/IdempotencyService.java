package com.bank.system.service;

import com.bank.system.model.IdempotencyKey;
import com.bank.system.repository.IdempotencyKeyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class IdempotencyService {
    @Autowired
    private IdempotencyKeyRepository repository;

    public Optional<String> getResponse(String key) {
        return repository.findById(key).map(IdempotencyKey::getResponseBody);
    }

    @Transactional
    public void saveResponse(String key, String response) {
        IdempotencyKey idKey = IdempotencyKey.builder()
                .idKey(key)
                .responseBody(response)
                .build();
        repository.save(idKey);
    }
}
