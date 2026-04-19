package com.pe.yapez_sales.core.service;

import java.util.List;

import com.pe.yapez_sales.core.dto.ResumeOrderProductDto;
import com.pe.yapez_sales.domain.entity.Order;

public interface OrderService {

    List<Order> getAllOrder() ;

    ResumeOrderProductDto getResumeOrderProduct();

}
