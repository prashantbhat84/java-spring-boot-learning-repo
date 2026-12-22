package com.duesteer.main.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.duesteer.main.DTO.PricingResponseDTO;
import com.prashant.service.PricingService;

@RestController
@RequestMapping("/pricing")
public class PricingController {

    private final PricingService pricingService;

    public PricingController(PricingService pricingService) {
        this.pricingService = pricingService;
    }

    @GetMapping
    public PricingResponseDTO getPricing() {
        return pricingService.getPricing();
    }

    @GetMapping("/{id}")
    public String getPricingById(@PathVariable Long id) {
        return pricingService.getPricingById(id);
    }
    

}
