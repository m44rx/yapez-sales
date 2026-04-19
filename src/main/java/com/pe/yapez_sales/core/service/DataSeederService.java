package com.pe.yapez_sales.core.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.datafaker.Faker;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pe.yapez_sales.core.repository.OrderRepository;
import com.pe.yapez_sales.core.repository.OrderItemRepository;
import com.pe.yapez_sales.core.repository.PaymentRepository;
import com.pe.yapez_sales.core.repository.ShipmentRepository;
import com.pe.yapez_sales.domain.entity.Order;
import com.pe.yapez_sales.domain.entity.OrderItem;
import com.pe.yapez_sales.domain.entity.Payment;
import com.pe.yapez_sales.domain.entity.Shipment;
import com.pe.yapez_sales.domain.entity.ShippingAddress;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;
import java.util.Locale;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class DataSeederService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final PaymentRepository paymentRepository;
    private final ShipmentRepository shipmentRepository;

    private final Faker faker = new Faker(Locale.forLanguageTag("es"));

    @Transactional
    public Order seedSingleOrderFullData() {
        log.info("[UPLOAD-INFO] Init process for Sales");
        
        // 1. Crear Order (Entidad Padre)
        Order order = new Order();
        order.setCustomerId(faker.number().numberBetween(1, 100)); // Simulando ID de yapez-customer
        
        String uniqueId = UUID.randomUUID().toString().substring(0, 8);
        order.setOrderNumber("ORD-" + faker.number().digits(6) + "-" + uniqueId);
        order.setStatus(Order.OrderStatus.values()[faker.number().numberBetween(0, Order.OrderStatus.values().length)]);
        
        // Guardamos para obtener el ID generado por PostgreSQL
        Order savedOrder = orderRepository.save(order);
        log.info("[UPLOAD-INFO] Save order: {}", savedOrder.getId());

        // 2. Crear OrderItems (Entidad Hija)
        int numItems = faker.number().numberBetween(1, 5);
        BigDecimal totalAmount = BigDecimal.ZERO;
        
        for (int i = 0; i < numItems; i++) {
            OrderItem item = new OrderItem();
            item.setOrder(savedOrder);
            item.setProductId(faker.number().numberBetween(1, 200)); // Simulando ID de yapez-catalog
            item.setQuantity(faker.number().numberBetween(1, 5));
            
            // Precio unitario entre 10.00 y 500.00
            double priceDouble = faker.number().randomDouble(2, 10, 500);
            BigDecimal unitPrice = BigDecimal.valueOf(priceDouble);
            item.setUnitPrice(unitPrice);
            
            BigDecimal subtotal = unitPrice.multiply(BigDecimal.valueOf(item.getQuantity()));
            item.setSubtotal(subtotal);
            
            totalAmount = totalAmount.add(subtotal);
            
            var savedItem = orderItemRepository.save(item);
            log.info("[UPLOAD-INFO] Save order item: {}", savedItem.getId());
        }

        // 3. Actualizar el monto total de la orden sumando los subtotales
        savedOrder.setTotalAmount(totalAmount);
        savedOrder = orderRepository.save(savedOrder);

        // 4. Crear Payment (Pago) asociado a la orden
        Payment payment = new Payment();
        payment.setOrder(savedOrder);
        payment.setPaymentMethod(Payment.PaymentMethod.values()[faker.number().numberBetween(0, Payment.PaymentMethod.values().length)]);
        payment.setPaymentStatus(Payment.PaymentStatus.COMPLETED); // Simulamos un pago exitoso
        payment.setAmount(totalAmount);
        payment.setTransactionId("TXN-" + UUID.randomUUID().toString().substring(0, 10).toUpperCase());
        payment.setPaymentProvider(faker.options().option("Stripe", "PayPal", "MercadoPago", "Yape"));
        // Guardando un string en formato JSON real para la columna jsonb de metadata
        payment.setMetadata("{\"user_ip\": \"" + faker.internet().ipV4Address() + "\", \"device\": \"web\"}");
        paymentRepository.save(payment);
        log.info("[UPLOAD-INFO] Save payment for order: {}", savedOrder.getId());

        // 5. Crear Shipment (Envío) asociado a la orden
        Shipment shipment = new Shipment();
        shipment.setOrder(savedOrder);
        shipment.setTrackingNumber("TRK-" + faker.number().digits(12));
        shipment.setCarrier(Shipment.Carrier.values()[faker.number().numberBetween(0, Shipment.Carrier.values().length)]);
        shipment.setStatus(Shipment.ShipmentStatus.PENDING);
        
        ShippingAddress address = new ShippingAddress(
                faker.address().streetName(),
                faker.address().buildingNumber(),
                faker.address().city(),
                faker.address().state(),
                faker.address().zipCode(),
                "Perú"
        );
        shipment.setShippingAddress(address);
        shipment.setShippingCost(BigDecimal.valueOf(faker.number().randomDouble(2, 5, 25)));
        shipment.setEstimatedDelivery(LocalDate.now().plusDays(faker.number().numberBetween(2, 7)));
        shipment.setCarrierMetadata(Map.of("fragile", faker.bool().bool(), "express_delivery", faker.bool().bool()));
        shipmentRepository.save(shipment);
        log.info("[UPLOAD-INFO] Save shipment for order: {}", savedOrder.getId());

        return savedOrder;
    }
}