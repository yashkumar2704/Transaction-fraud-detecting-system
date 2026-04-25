# 💳 Credit Card Fraud Detection System

## 🚀 Overview

This project is a full-stack machine learning system that detects fraudulent credit card transactions in real-time.

The system uses a trained ML model served via FastAPI, integrated with a Spring Boot backend, and a simple frontend for user interaction.

---

## 🧠 Features

* Fraud detection using Machine Learning
* Handles imbalanced dataset using SMOTE
* Multiple models trained and compared:

  * Logistic Regression
  * Random Forest
  * XGBoost
* Evaluation using:

  * Precision
  * Recall (focus metric)
  * F1-score
  * ROC-AUC
* Real-time prediction using REST APIs

---

## 🏗️ Architecture

User → Frontend → Spring Boot → FastAPI → ML Model → Prediction

---

## ⚙️ Tech Stack

### Backend

* Java (Spring Boot)

### ML Service

* Python
* FastAPI
* Scikit-learn
* XGBoost

### Frontend

* HTML
* CSS
* JavaScript

---

## 📊 Dataset

* Credit Card Fraud Detection Dataset (Kaggle)
* Highly imbalanced dataset (fraud vs normal transactions)

---

## 🔍 Key Concepts Used

* Data preprocessing
* Feature scaling
* SMOTE (handling class imbalance)
* Model evaluation metrics
* PCA-transformed features (V1–V28)

---

## ▶️ How to Run

### 1️⃣ Start ML Server (FastAPI)

```bash
python -m uvicorn app:app --port 8002
```

### 2️⃣ Start Backend (Spring Boot)

```bash
mvn spring-boot:run
```

### 3️⃣ Open Frontend

```
http://localhost:8080
```

---

## 📌 Sample Input

```json
{
  "Time": 472,
  "V1": -2.31,
  "V2": 1.95,
  ...
  "V28": -0.14,
  "Amount": 0
}
```

---

## 📈 Output

* ✅ Normal Transaction
* 🚨 Fraud Detected

---

## 💡 Key Learnings

* Handling imbalanced datasets using SMOTE
* Importance of Recall in fraud detection
* Model deployment using FastAPI
* Backend integration with Spring Boot
* Building full-stack ML applications

---

## 💬 Conclusion

This project demonstrates how machine learning can be integrated into a real-time system to detect fraudulent transactions effectively.

---

## 👨‍💻 Author

Yash Kumar
