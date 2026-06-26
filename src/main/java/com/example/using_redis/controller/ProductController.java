package com.example.using_redis.controller;


import com.example.using_redis.model.ProductModel;
import com.example.using_redis.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public List<ProductModel> getAll() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ProductModel getById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @PostMapping
    public ProductModel create(@RequestBody ProductModel product) {
        return productService.createProduct(product);
    }
}