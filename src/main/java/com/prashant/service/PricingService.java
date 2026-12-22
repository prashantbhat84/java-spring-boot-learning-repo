package com.prashant.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.duesteer.main.DTO.PricingPlanDTO;
import com.duesteer.main.DTO.PricingResponseDTO;
@Service
public class PricingService {

      public PricingResponseDTO getPricing() {

        List<PricingPlanDTO> plans = List.of(
            new PricingPlanDTO("Monthly", 9.99),
            new PricingPlanDTO("Yearly", 59.99)
        );

        return new PricingResponseDTO(
            "Duesteer",
            "USD",
            plans
        );
    }

    public String getPricingById(Long id) {
        System.out.println("Fetching pricing details for ID: " + id);
        return "Pricing details for ID: " + id;
    }
}
