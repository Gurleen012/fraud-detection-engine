import numpy as np
import pandas as pd
from xgboost import XGBClassifier
from sklearn.model_selection import train_test_split
from sklearn.metrics import classification_report
import joblib

# Generate synthetic fraud data
np.random.seed(42)
n = 10000

data = pd.DataFrame({
    'amount': np.random.exponential(100, n),
    'hour': np.random.randint(0, 24, n),
    'day_of_week': np.random.randint(0, 7, n),
    'merchant_risk': np.random.uniform(0, 1, n),
    'customer_avg_amount': np.random.exponential(80, n),
})

# Fraud logic: high amount + night hour + high merchant risk
data['is_fraud'] = (
    (data['amount'] > 300) &
    ((data['hour'] < 6) | (data['hour'] > 22)) &
    (data['merchant_risk'] > 0.7)
).astype(int)

# Add some random fraud
random_fraud = np.random.random(n) < 0.02
data['is_fraud'] = np.maximum(data['is_fraud'], random_fraud.astype(int))

X = data.drop('is_fraud', axis=1)
y = data['is_fraud']

X_train, X_test, y_train, y_test = train_test_split(X, y, test_size=0.2)

model = XGBClassifier(n_estimators=100, max_depth=4, random_state=42)
model.fit(X_train, y_train)

y_pred = model.predict(X_test)
print(classification_report(y_test, y_pred))

joblib.dump(model, 'fraud_model.pkl')
print("Model saved as fraud_model.pkl")