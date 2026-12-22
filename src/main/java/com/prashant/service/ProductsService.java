package com.prashant.service;

import org.springframework.stereotype.Service;

@Service
public class ProductsService {
  public String getProducts() {
        return "{\"message\":\"List of products returned successfully\"}";
    }

    public String getProductById(Long id) {
        System.out.println("Fetching product details for ID: " + id);
        return "Product details for ID: " + id;
    }
}
