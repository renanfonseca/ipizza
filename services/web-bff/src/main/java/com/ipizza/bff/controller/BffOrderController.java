package com.ipizza.bff.controller;

import com.ipizza.bff.client.OrderClient;
import com.ipizza.bff.dto.OrderDtos.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/bff/orders")
public class BffOrderController {

    private final OrderClient orderClient;

    public BffOrderController(OrderClient orderClient) {
        this.orderClient = orderClient;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(
            @CookieValue(name = "IPIZZA_TOKEN", required = false) String token,
            @RequestBody CreateOrderRequest request) {
        if (token == null || token.isBlank()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Faça login para finalizar o pedido.");
        }
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(orderClient.createOrder("Bearer " + token, request));
    }

    @GetMapping("/my")
    public ResponseEntity<List<OrderResponse>> myOrders(
            @CookieValue(name = "IPIZZA_TOKEN", required = false) String token) {
        if (token == null || token.isBlank()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Faça login para ver seus pedidos.");
        }
        return ResponseEntity.ok(orderClient.getMyOrders("Bearer " + token));
    }
}
