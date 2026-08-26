package com.example.productservice.event;

import com.example.productservice.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class OrderEventListener {

    private final ProductService productService;

    public OrderEventListener(ProductService productService) {
        this.productService = productService;
    }

    @KafkaListener(topics = "order-events", groupId = "product-service")
    public void onOrderCreated(OrderCreatedEvent event) {
        this.productService.handleOrderCreated(event);
    }
}
