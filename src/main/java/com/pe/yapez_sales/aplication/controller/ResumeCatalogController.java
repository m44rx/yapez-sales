package com.pe.yapez_sales.aplication.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pe.yapez_sales.core.dto.ResumeOrderProductDto;
import com.pe.yapez_sales.core.service.OrderService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/resume")
public class ResumeCatalogController {

    private final OrderService orderService;

    @GetMapping("/order-product")
    public ResponseEntity<ResumeOrderProductDto> getResumeOrderProduct() {
        log.info("Request received to fetch resume of orders and products");
        return ResponseEntity.ok(orderService.getResumeOrderProduct());
    }

}
