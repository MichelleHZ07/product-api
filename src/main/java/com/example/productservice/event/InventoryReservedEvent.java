package com.example.productservice.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventoryReservedEvent {
    private String eventId;
    private String eventType;
    private Long orderId;
    private Long productId;
    private int reservedQuantity;
    private int remainingQuantity;
    private LocalDateTime createdAt;
}
