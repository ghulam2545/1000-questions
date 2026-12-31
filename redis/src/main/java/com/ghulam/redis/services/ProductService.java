package com.ghulam.redis.services;

import com.ghulam.redis.dtos.CreateProductRequest;
import com.ghulam.redis.dtos.ProductDetailsResponse;
import com.ghulam.redis.dtos.UpdateProductRequest;
import com.ghulam.redis.entities.Product;
import com.ghulam.redis.repos.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Slf4j
@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional
    @CacheEvict(cacheNames = "product-search", allEntries = true)
    public ProductDetailsResponse create(CreateProductRequest request) {
        Product product = productRepository.save(new Product(request.name(), request.description(),
                request.price(), request.stock(), request.categoryId()));
        return toResponse(product);
    }

    @Transactional(readOnly = true)
    @Cacheable(cacheNames = "products", key = "#id")
    public ProductDetailsResponse get(String id) {
        log.info("CACHE MISS - hitting the DB from get()");
        return productRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
    }

    @Transactional
    @Caching(
            put = @CachePut(cacheNames = "products", key = "#id"),
            evict = @CacheEvict(cacheNames = "product-search", allEntries = true)
    )
    public ProductDetailsResponse update(String id, UpdateProductRequest request) {
        log.info("CACHE MISS - hitting the DB from update()");
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
        product.update(request.name(), request.description(), request.price(),
                request.stock(), request.categoryId());
        return toResponse(product);
    }

    private ProductDetailsResponse toResponse(Product product) {
        return new ProductDetailsResponse(product.getId(), product.getName(), product.getDescription(),
                product.getPrice(), product.getStock(), product.getCategoryId());
    }
}