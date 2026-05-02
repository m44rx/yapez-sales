package com.pe.yapez_sales.core.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.pe.yapez_sales.core.dto.ResumeOrderProductDto;
import com.pe.yapez_sales.domain.entity.Order;

public interface OrderService {

    List<Order> getAllOrder() ;

    ResumeOrderProductDto getResumeOrderProduct();

    Page<Order> getPaginatedOrders(Pageable pageable);

}
