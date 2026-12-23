package com.duesteer.main.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class ProductRequestDTO {
    @NotBlank(message = "Product name is required")
    private String name;

    @NotBlank(message = "Brand is required")
    private String brand;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be greater than zero")
    private Double price;

    public ProductRequestDTO() {
    }

    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public double getPrice() {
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

    public double setPrice(double price) {
        this.price = price;
        return this.price;
    }

}
