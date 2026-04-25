package com.example.fraud.controller;

import com.example.fraud.model.Transaction;
import com.example.fraud.service.FraudService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/fraud")
@CrossOrigin
public class FraudController {

    @Autowired
    private FraudService fraudService;

    @PostMapping("/predict")
    public String predict(@RequestBody Transaction transaction) {
        return fraudService.checkFraud(transaction);
    }
}