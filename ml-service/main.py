from fastapi import FastAPI
from pydantic import BaseModel
import joblib
import numpy as np

app = FastAPI()
model = joblib.load('fraud_model.pkl')

class Transaction(BaseModel):
    amount: float
    hour: int = 12
    day_of_week: int = 1
    merchant_risk: float = 0.5
    customer_avg_amount: float = 80.0

class FraudResponse(BaseModel):
    fraud_probability: float
    is_fraud: bool

@app.post("/predict", response_model=FraudResponse)
def predict(transaction: Transaction):
    features = np.array([[
        transaction.amount,
        transaction.hour,
        transaction.day_of_week,
        transaction.merchant_risk,
        transaction.customer_avg_amount
    ]])
    prob = model.predict_proba(features)[0][1]
    return FraudResponse(
        fraud_probability=round(float(prob), 4),
        is_fraud=bool(prob > 0.7)
    )

@app.get("/health")
def health():
    return {"status": "ok"}