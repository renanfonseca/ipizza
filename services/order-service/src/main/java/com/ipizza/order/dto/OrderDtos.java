package com.ipizza.order.dto;

import com.ipizza.order.model.Order;
import com.ipizza.order.model.OrderItem;
import com.ipizza.order.model.OrderStatus;
import com.ipizza.order.model.PaymentMethod;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class OrderDtos {

    public record OrderItemRequest(
        @NotNull UUID variantId,
        @Positive int quantity
    ) {}

    public record CreateOrderRequest(
        @NotBlank String deliveryAddress,
        @NotNull PaymentMethod paymentMethod,
        @NotEmpty @Valid List<OrderItemRequest> items
    ) {}

    public record MenuVariantResponse(
        UUID variantId,
        UUID menuItemId,
        String itemName,
        String sizeLabel,
        BigDecimal price,
        boolean available
    ) {}

    public record OrderItemResponse(
        UUID variantId,
        String itemName,
        String sizeLabel,
        int quantity,
        BigDecimal unitPrice
    ) {
        public static OrderItemResponse from(OrderItem item) {
            return new OrderItemResponse(
                item.getVariantId(),
                item.getItemName(),
                item.getSizeLabel(),
                item.getQuantity(),
                item.getUnitPrice()
            );
        }
    }

    public record OrderResponse(
        UUID id,
        String deliveryAddress,
        PaymentMethod paymentMethod,
        OrderStatus status,
        BigDecimal totalAmount,
        Instant createdAt,
        List<OrderItemResponse> items
    ) {
        public static OrderResponse from(Order order) {
            return new OrderResponse(
                order.getId(),
                order.getDeliveryAddress(),
                order.getPaymentMethod(),
                order.getStatus(),
                order.getTotalAmount(),
                order.getCreatedAt(),
                order.getItems().stream().map(OrderItemResponse::from).toList()
            );
        }
    }
}
