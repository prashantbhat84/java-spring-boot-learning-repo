package com.duesteer.main.DTO;

public class PricingPlanDTO {
     private String name;
    private double price;

    public PricingPlanDTO(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

}
