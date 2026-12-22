package com.prashant.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prashant.service.ProductsService;

@RestController
@RequestMapping("/products")
public class ProductsController {
    final ProductsService productsService;

    public ProductsController(ProductsService productsService) {
        this.productsService = productsService;
    }
     @GetMapping
    public String sayHello() {
        return productsService.getProducts();
    }

}
