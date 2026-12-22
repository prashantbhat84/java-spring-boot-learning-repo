package com.duesteer.main.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.duesteer.main.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {
private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping
    public String getPayments() {
        return paymentService.getPayments();
    }

    @GetMapping("/{id}")
    public String getPaymentById(@PathVariable Long id) {
        return paymentService.getPaymentById(id);
    }
}
