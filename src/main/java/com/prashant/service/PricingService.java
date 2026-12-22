package com.prashant.service;

import org.springframework.stereotype.Service;

@Service
public class PricingService {

    public String getPricing() {
        return "{\"message\":\"Pricing details returned successfully\"}";
    }

    public String getPricingById(Long id) {
        System.out.println("Fetching pricing details for ID: " + id);
        return "Pricing details for ID: " + id;
    }
}
