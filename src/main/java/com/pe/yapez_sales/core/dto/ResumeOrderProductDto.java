package com.pe.yapez_sales.core.dto;

import java.util.List;

import com.pe.yapez_sales.domain.entity.Order;

public record ResumeOrderProductDto(
    List<ProductClientDto> products,
    List<Order> orders
) {
}
