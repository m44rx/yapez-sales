package com.pe.yapez_sales.aplication.controller;

import com.pe.yapez_sales.core.service.DataSeederService;
import com.pe.yapez_sales.core.service.OrderService;
import com.pe.yapez_sales.domain.entity.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/v1/seeder")
@RequiredArgsConstructor
public class DataSeederController {

    private final DataSeederService dataSeederService;
    private final OrderService orderService;

    @PostMapping("/orders")
    public ResponseEntity<Map<String, Object>> generateRandomOrder() {
        Order order = dataSeederService.seedSingleOrderFullData();
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "message", "Order data generated successfully",
                "orderId", order.getId()));
    }

    @GetMapping("/order-list")
    public ResponseEntity<List<Order>> getAllInformatioEntity(@RequestParam String param) {
        return ResponseEntity.ok(orderService.getAllOrder());

    }

}