package com.duesteer.main.DTO;

import java.util.List;

public class PricingResponseDTO  {

    private String product;
    private String currency;
        private List<PricingPlanDTO> plans;

        public PricingResponseDTO(
            String product,
            String currency,
            List<PricingPlanDTO> plans) {

        this.product = product;
        this.currency = currency;
        this.plans = plans;
    }

    public String getProduct() {
        return product;
    }

    public String getCurrency() {
        return currency;
    }

    public List<PricingPlanDTO> getPlans() {
        return plans;
    }
}