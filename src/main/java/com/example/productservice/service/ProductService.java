package com.example.productservice.service;

import com.example.productservice.entity.Product;
import com.example.productservice.event.InventoryEventPublisher;
import com.example.productservice.event.InventoryReservedEvent;
import com.example.productservice.event.OrderCreatedEvent;
import com.example.productservice.exception.ProductNotFoundException;
import com.example.productservice.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@Slf4j
public class ProductService {

    private final ProductRepository repo;
    private final InventoryEventPublisher publisher;

    public ProductService(ProductRepository repo, InventoryEventPublisher publisher) {
        this.repo = repo;
        this.publisher = publisher;
    }

    public List<Product> getAll() {
        return repo.findAll();
    }

    public Product getById(Long id) {
        Product p = repo.findById(id);
        if (p == null) {
            throw new ProductNotFoundException(id);
        }
        return p;
    }

    public Product create(Product p) {
        p.setId(null);
        return repo.save(p);
    }

    public Product update(Long id, Product p) {
        if (!repo.existsById(id)) {
            throw new ProductNotFoundException(id);
        }
        p.setId(id);
        return repo.save(p);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ProductNotFoundException(id);
        }
        repo.deleteById(id);
    }

    public Product reduceInventory(Long productId, int quantity) {
        Product updated = repo.reduceQuantity(productId, quantity);
        log.info("Product {} inventory changed from {} to {}",
                productId, updated.getQuantity() + quantity, updated.getQuantity());
        return updated;
    }

    // Kafka 消费者调用：收到 ORDER_CREATED → 扣库存 → 发 INVENTORY_RESERVED
    public void handleOrderCreated(OrderCreatedEvent event) {
        log.info("Received ORDER_CREATED event for order {}", event.getOrderId());

        Product updated = reduceInventory(event.getProductId(), event.getQuantity());

        InventoryReservedEvent reserved = new InventoryReservedEvent();
        reserved.setEventId(UUID.randomUUID().toString());
        reserved.setEventType("INVENTORY_RESERVED");
        reserved.setOrderId(event.getOrderId());
        reserved.setProductId(event.getProductId());
        reserved.setReservedQuantity(event.getQuantity());
        reserved.setRemainingQuantity(updated.getQuantity());
        reserved.setCreatedAt(LocalDateTime.now());

        this.publisher.publishInventoryReserved(reserved);
    }
}