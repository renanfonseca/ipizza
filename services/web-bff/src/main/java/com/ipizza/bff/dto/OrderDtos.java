package com.ipizza.bff.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class OrderDtos {

    public record OrderItemRequest(UUID variantId, int quantity) {}

    public record CreateOrderRequest(
        String deliveryAddress,
        String paymentMethod,
        List<OrderItemRequest> items
    ) {}

    public record OrderItemResponse(
        UUID variantId,
        String itemName,
        String sizeLabel,
        int quantity,
        BigDecimal unitPrice
    ) {}

    public record OrderResponse(
        UUID id,
        String deliveryAddress,
        String paymentMethod,
        String status,
        BigDecimal totalAmount,
        Instant createdAt,
        List<OrderItemResponse> items
    ) {}
}
