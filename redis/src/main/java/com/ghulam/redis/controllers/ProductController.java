package com.ghulam.redis.controllers;

import com.ghulam.redis.dtos.CreateProductRequest;
import com.ghulam.redis.dtos.ProductDetailsResponse;
import com.ghulam.redis.dtos.UpdateProductRequest;
import com.ghulam.redis.services.ProductService;
import com.ghulam.redis.services.SearchService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;
    private final SearchService searchService;

    public ProductController(ProductService productService,
                             SearchService searchService) {
        this.productService = productService;
        this.searchService = searchService;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreateProductRequest request) {
        ProductDetailsResponse out = productService.create(request);
        return ResponseEntity.ok(out);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable String id) {
        ProductDetailsResponse out = productService.get(id);
        return ResponseEntity.ok(out);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @RequestBody UpdateProductRequest request) {
        ProductDetailsResponse out = productService.update(id, request);
        return ResponseEntity.ok(out);
    }

    @GetMapping("/search")
    public ResponseEntity<?> search(@RequestParam String q) {
        List<ProductDetailsResponse> out = searchService.search(q);
        return ResponseEntity.ok(out);
    }
}