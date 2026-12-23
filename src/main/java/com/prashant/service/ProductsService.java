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

    public String getProductByType(String type, String brand) {
        boolean isTypeEmpty = (type == null || type.isBlank());
        boolean isBrandEmpty = (brand == null || brand.isBlank());
        if (isTypeEmpty && isBrandEmpty) {
            return "Both type and brand are missing";
        } else if (isTypeEmpty) {
            return "Product brand is " + brand;
        } else if (isBrandEmpty) {
            return "Product type is " + type;
        }

        return "Product type is " + type + " and brand is " + brand;
    }
}
