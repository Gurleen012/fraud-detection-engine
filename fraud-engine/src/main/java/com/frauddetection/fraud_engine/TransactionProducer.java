package com.frauddetection.fraud_engine;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class TransactionProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private static final String TOPIC = "transactions";

    public TransactionProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendTransaction(String transactionJson) {
        kafkaTemplate.send(TOPIC, transactionJson);
        System.out.println("Sent to Kafka: " + transactionJson);
    }
}