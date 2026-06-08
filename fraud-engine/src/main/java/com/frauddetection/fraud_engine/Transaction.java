package com.frauddetection.fraud_engine;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String transactionId;
    private Double amount;
    private String merchantId;
    private String customerId;
    private String status;
    private Double fraudProbability;
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String t) { this.transactionId = t; }
    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
    public String getMerchantId() { return merchantId; }
    public void setMerchantId(String m) { this.merchantId = m; }
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String c) { this.customerId = c; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Double getFraudProbability() { return fraudProbability; }
    public void setFraudProbability(Double f) { this.fraudProbability = f; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}