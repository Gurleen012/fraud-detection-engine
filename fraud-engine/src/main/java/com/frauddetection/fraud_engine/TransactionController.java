package com.frauddetection.fraud_engine;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionProducer producer;
    private final TransactionRepository repository;
    private final ObjectMapper objectMapper;

    public TransactionController(TransactionProducer producer,
                                 TransactionRepository repository,
                                 ObjectMapper objectMapper) {
        this.producer = producer;
        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    @PostMapping
    public ResponseEntity<String> submitTransaction(
            @RequestBody Transaction transaction) {
        try {
            String json = objectMapper.writeValueAsString(transaction);
            producer.sendTransaction(json);
            return ResponseEntity.ok("Transaction submitted to Kafka");
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Error: " + e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Transaction>> getAllTransactions() {
        return ResponseEntity.ok(repository.findAll());
    }
}