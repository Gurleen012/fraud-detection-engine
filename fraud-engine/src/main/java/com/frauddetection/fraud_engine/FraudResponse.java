package com.frauddetection.fraud_engine;

public class FraudResponse {
    private Double fraudProbability;
    private boolean fraud;

    public Double getFraudProbability() { return fraudProbability; }
    public void setFraudProbability(Double fraudProbability) {
        this.fraudProbability = fraudProbability;
    }
    public boolean isFraud() { return fraud; }
    public void setFraud(boolean fraud) { this.fraud = fraud; }
}