package com.ghulam.redis.dtos;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductDetailsResponse(String id, String name, String description,
                                     BigDecimal price, Integer stock, UUID categoryId) {
}