package com.pe.yapez_sales.core.service;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.pe.yapez_sales.core.client.CatalogClient;
import com.pe.yapez_sales.core.dto.ProductClientDto;
import com.pe.yapez_sales.core.dto.ResumeOrderProductDto;
import com.pe.yapez_sales.core.repository.OrderRepository;
import com.pe.yapez_sales.domain.entity.Order;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CatalogClient catalogClient;

    @Override
    public List<Order> getAllOrder() {
        return orderRepository.findAll();
    }

    @Override
    public Page<Order> getPaginatedOrders(Pageable pageable) {
        return orderRepository.findAll(pageable);
    }

    @Override
    public ResumeOrderProductDto getResumeOrderProduct() {
        List<Integer> intElements = this.obtenerCuatroNumerosAleatorios(3000, 10000);

        List<Order> orderList = orderRepository.findAllById(intElements);

        List<ProductClientDto> productList = this.getProductClient();

        return new ResumeOrderProductDto(productList, orderList);

    }

    public List<ProductClientDto> getProductClient() {

        List<ProductClientDto> randomProducts = Collections.emptyList();
        try {
            randomProducts = catalogClient.getRandomProducts();
        } catch (Exception e) {
            log.error("[YAPEZ-SALE] Error con el servicio client de catalog: {}", e.getMessage());
        }

        return randomProducts;
    }

    public List<Integer> obtenerCuatroNumerosAleatorios(int limiteInferior, int limiteSuperior) {

        if (limiteInferior > limiteSuperior) {
            throw new IllegalArgumentException("El límite inferior no puede ser mayor al superior");
        }

        Random random = new Random();
        int[] numeros = new int[4];

        for (int i = 0; i < numeros.length; i++) {
            // nextInt((max - min) + 1) + min -> genera entre min y max inclusive
            numeros[i] = random.nextInt(limiteSuperior - limiteInferior + 1) + limiteInferior;
        }

        return Arrays.stream(numeros).boxed().collect(Collectors.toList());
    }

}
