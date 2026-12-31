package com.ghulam.redis.services;

import com.ghulam.redis.dtos.ProductDetailsResponse;
import com.ghulam.redis.entities.Product;
import com.ghulam.redis.repos.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class SearchService {
    private final ProductRepository productRepository;

    public SearchService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional(readOnly = true)
    @Cacheable(cacheNames = "product-search", key = "#query.trim().toLowerCase()")
    public List<ProductDetailsResponse> search(String query) {
        log.info("CACHE MISS - hitting the DB for search()");
        List<ProductDetailsResponse> results = new ArrayList<>();
        for (Product product : productRepository.findByNameContainingIgnoreCase(query.trim())) {
            results.add(new ProductDetailsResponse(product.getId(), product.getName(),
                    product.getDescription(), product.getPrice(), product.getStock(), product.getCategoryId()));
        }
        return results;
    }
}