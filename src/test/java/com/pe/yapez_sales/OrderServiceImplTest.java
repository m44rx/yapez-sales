package com.pe.yapez_sales;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.pe.yapez_sales.core.client.CatalogClient;
import com.pe.yapez_sales.core.dto.ProductClientDto;
import com.pe.yapez_sales.core.dto.ResumeOrderProductDto;
import com.pe.yapez_sales.core.repository.OrderRepository;
import com.pe.yapez_sales.core.service.OrderServiceImpl;
import com.pe.yapez_sales.domain.entity.Order;

@ExtendWith(MockitoExtension.class)
class OrderServiceImplTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private CatalogClient catalogClient;

    @InjectMocks
    private OrderServiceImpl orderService;

    @Test
    void getAllOrder_shouldReturnOrderList() {
        // Arrange
        Order order = new Order();
        when(orderRepository.findAll()).thenReturn(List.of(order));

        // Act
        List<Order> result = orderService.getAllOrder();

        // Assert
        assertThat(result).hasSize(1);
        verify(orderRepository).findAll();
    }

    @Test
    void getPaginatedOrders_shouldReturnOrderPage() {
        // Arrange
        Pageable pageable = PageRequest.of(0, 10);
        Order order = new Order();
        Page<Order> page = new PageImpl<>(List.of(order));
        
        when(orderRepository.findAll(pageable)).thenReturn(page);

        // Act
        Page<Order> result = orderService.getPaginatedOrders(pageable);

        // Assert
        assertThat(result).isNotNull();
        assertThat(result.getContent()).hasSize(1);
        verify(orderRepository).findAll(pageable);
    }

    @Test
    void getResumeOrderProduct_shouldReturnCombinedDto() {
        // Arrange
        Order order = new Order();
        ProductClientDto product = mock(ProductClientDto.class);
        
        when(orderRepository.findAllById(anyList())).thenReturn(List.of(order));
        when(catalogClient.getRandomProducts()).thenReturn(List.of(product));

        // Act
        ResumeOrderProductDto result = orderService.getResumeOrderProduct();

        // Assert
        assertThat(result).isNotNull();
        verify(orderRepository).findAllById(anyList());
        verify(catalogClient).getRandomProducts();
    }

    @Test
    void getProductClient_whenExceptionOccurs_shouldReturnEmptyList() {
        // Arrange
        when(catalogClient.getRandomProducts()).thenThrow(new RuntimeException("Error simulado de Feign Client"));

        // Act
        List<ProductClientDto> result = orderService.getProductClient();

        // Assert
        assertThat(result).isEmpty();
        verify(catalogClient).getRandomProducts();
    }

    @Test
    void obtenerCuatroNumerosAleatorios_shouldReturnNumbersWithinRange() {
        List<Integer> result = orderService.obtenerCuatroNumerosAleatorios(3000, 10000);
        assertThat(result).hasSize(4);
        result.forEach(num -> assertThat(num).isBetween(3000, 10000));
    }

    @Test
    void obtenerCuatroNumerosAleatorios_whenMinIsGreaterThanMax_shouldThrowException() {
        assertThatThrownBy(() -> orderService.obtenerCuatroNumerosAleatorios(5000, 1000))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("El límite inferior no puede ser mayor al superior");
    }
}