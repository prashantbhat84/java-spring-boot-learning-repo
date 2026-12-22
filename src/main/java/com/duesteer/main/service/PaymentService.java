package com.duesteer.main.service;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {

public String getPayments() {
        return "List of payments";
    }

    public String getPaymentById(Long id) {
        return "Payment details for ID: " + id;
    }
}
