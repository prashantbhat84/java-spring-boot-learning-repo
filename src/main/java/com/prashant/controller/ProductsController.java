package com.prashant.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.duesteer.main.DTO.ProductRequestDTO;
import com.duesteer.main.DTO.ProductResponseDTO;
import com.duesteer.main.exception.ProductNotFoundException;
import com.prashant.service.ProductsService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/products")
public class ProductsController {
    final ProductsService productsService;

    public ProductsController(ProductsService productsService) {
        this.productsService = productsService;
    }

    @GetMapping("/{id}")
    public String getProductById(@PathVariable("id") Long id) {
        if (id != 1) {
            throw new ProductNotFoundException(
                    "Product not found with ID: " + id);
        }
        return productsService.getProductById(id);
    }

    @GetMapping
    public String getProductByType(@RequestParam(value = "type", required = false) String type,
            @RequestParam(value = "brand", required = false) String brand) {
        return productsService.getProductByType(type, brand);

    }

    @PostMapping
    public ResponseEntity<ProductResponseDTO> createProduct(@Valid @RequestBody ProductRequestDTO productRequestDTO) {
        String name = productRequestDTO.getName();
        String brand = productRequestDTO.getBrand();
        double price = productRequestDTO.getPrice();

        // Here you can add logic to save the product to a database or perform other
        // operations
        final String responseMessage = "Product created successfully: Name=" + name + ", Brand=" + brand + ", Price="
                + price;
        ProductResponseDTO productResponseDTO = new ProductResponseDTO(responseMessage);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                productResponseDTO);

    }
}
