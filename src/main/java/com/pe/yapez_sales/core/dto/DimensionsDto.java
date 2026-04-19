package com.pe.yapez_sales.core.dto;

import java.math.BigDecimal;

public record DimensionsDto(
        BigDecimal length,
        BigDecimal width,
        BigDecimal height
    ){}

