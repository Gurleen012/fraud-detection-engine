package com.frauddetection.fraud_engine;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TransactionConsumer {

    private final TransactionRepository repository;
    private final ObjectMapper objectMapper;
    private final RestTemplate restTemplate;

    public TransactionConsumer(TransactionRepository repository,
                               ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
        this.restTemplate = new RestTemplate();
    }

    @KafkaListener(topics = "transactions", groupId = "fraud-group")
    public void consume(String transactionJson) {
        try {
            Transaction transaction = objectMapper
                    .readValue(transactionJson, Transaction.class);

            // Call Python FastAPI ML model
            String mlUrl = "http://localhost:8000/predict";
            FraudRequest request = new FraudRequest(transaction.getAmount());
            FraudResponse response = restTemplate.postForObject(
                    mlUrl, request, FraudResponse.class);

            if (response != null) {
                transaction.setFraudProbability(response.getFraudProbability());
                transaction.setStatus(response.isFraud() ? "FRAUD" : "LEGITIMATE");
            } else {
                transaction.setStatus("UNKNOWN");
            }

            repository.save(transaction);
            System.out.println("Saved transaction: " + transaction.getStatus());

        } catch (Exception e) {
            System.err.println("Error processing transaction: " + e.getMessage());
        }
    }
}