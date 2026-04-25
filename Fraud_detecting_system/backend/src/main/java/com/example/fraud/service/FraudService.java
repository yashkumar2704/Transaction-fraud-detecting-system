package com.example.fraud.service;

import com.example.fraud.model.Transaction;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class FraudService {

    private final String FASTAPI_URL = "http://127.0.0.1:8003/predict";

    public String checkFraud(Transaction transaction) {

        RestTemplate restTemplate = new RestTemplate();

        String response = restTemplate.postForObject(
                FASTAPI_URL,
                transaction,
                String.class
        );

        return response;
    }
}