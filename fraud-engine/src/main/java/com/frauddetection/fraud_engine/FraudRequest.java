package com.frauddetection.fraud_engine;

public class FraudRequest {
    private Double amount;

    public FraudRequest(Double amount) {
        this.amount = amount;
    }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
}