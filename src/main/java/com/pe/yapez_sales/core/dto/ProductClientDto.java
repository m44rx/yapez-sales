package com.pe.yapez_sales.core.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductClientDto(
    Integer id,
    String sku,
    String name,
    String description,
    CategoryDto category,
    String brand,
    BigDecimal weightGrams,
    DimensionsDto dimensions,
    Boolean isActive,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
