package com.pe.yapez_sales.core.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import com.pe.yapez_sales.core.dto.ProductClientDto;

@FeignClient(name = "yapez-catalog", url = "${yapez.clients.catalog.url}")
public interface CatalogClient {

    @GetMapping("/api/v1/products/random")
    List<ProductClientDto> getRandomProducts();

}
