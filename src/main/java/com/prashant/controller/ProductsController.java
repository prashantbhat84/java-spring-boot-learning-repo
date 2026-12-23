package com.prashant.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.prashant.service.ProductsService;

@RestController
@RequestMapping("/products")
public class ProductsController {
    final ProductsService productsService;

    public ProductsController(ProductsService productsService) {
        this.productsService = productsService;
    }

    @GetMapping("/{id}")
    public String getProductById(@PathVariable("id") Long id) {
        return productsService.getProductById(id);
    }

    @GetMapping
    public String getProductByType(@RequestParam(value = "type", required = false) String type,
            @RequestParam(value = "brand", required = false) String brand) {
        return productsService.getProductByType(type, brand);

    }
}
