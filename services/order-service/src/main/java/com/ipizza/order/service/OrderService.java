package com.ipizza.order.service;

import com.ipizza.order.client.MenuClient;
import com.ipizza.order.dto.OrderDtos.*;
import com.ipizza.order.model.Order;
import com.ipizza.order.model.OrderItem;
import com.ipizza.order.repository.OrderRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final MenuClient menuClient;

    public OrderService(OrderRepository orderRepository, MenuClient menuClient) {
        this.orderRepository = orderRepository;
        this.menuClient = menuClient;
    }

    @Transactional
    public OrderResponse createOrder(UUID userId, String bearerToken, CreateOrderRequest request) {
        var order = new Order(userId, request.deliveryAddress(), request.paymentMethod());

        for (var itemReq : request.items()) {
            MenuVariantResponse variant = fetchVariantSafely(bearerToken, itemReq.variantId());

            if (!variant.available()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Item indisponível no momento: " + variant.itemName());
            }

            order.addItem(new OrderItem(
                variant.variantId(),
                variant.itemName(),
                variant.sizeLabel(),
                itemReq.quantity(),
                variant.price()
            ));
        }

        return OrderResponse.from(orderRepository.save(order));
    }

    public List<OrderResponse> findUserOrders(UUID userId) {
        return orderRepository.findAllByUserIdOrderByCreatedAtDesc(userId).stream()
                .map(OrderResponse::from)
                .toList();
    }

    private MenuVariantResponse fetchVariantSafely(String bearerToken, UUID variantId) {
        try {
            return menuClient.getVariantById(bearerToken, variantId);
        } catch (HttpClientErrorException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Item não encontrado no cardápio: " + variantId);
        }
    }
}
