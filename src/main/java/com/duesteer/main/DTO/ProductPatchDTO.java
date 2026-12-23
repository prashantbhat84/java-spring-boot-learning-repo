package com.duesteer.main.DTO;

import jakarta.validation.constraints.Positive;

public class ProductPatchDTO {

    private String name;

    private String brand;

    @Positive(message = "Price must be greater than zero")
    private Double price;

    public ProductPatchDTO() {
    }

    // Generate getters and setters
    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public Double getPrice() {
        return price;
    }

    public String setName(String name) {
        this.name = name;
        return this.name;
    }

    public String setBrand(String brand) {
        this.brand = brand;
        return this.brand;
    }

    public Double setPrice(double price) {
        this.price = price;
        return this.price;
    }
}