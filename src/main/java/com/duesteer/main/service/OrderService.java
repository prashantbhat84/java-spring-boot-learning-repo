package com.duesteer.main.service;

import org.springframework.stereotype.Service;

@Service
public class OrderService {
public String getOrders() {
        return "List of orders";
    }

    public String getOrderById(Long id) {
        System.out.println("Fetching order details for ID: " + id);
        return "Order details for ID: " + id;
    }
}
