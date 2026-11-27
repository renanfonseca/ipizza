package com.ipizza.bff.client;

import com.ipizza.bff.dto.OrderDtos.*;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;
import java.util.List;

@HttpExchange("/orders")
public interface OrderClient {

    @PostExchange
    OrderResponse createOrder(
        @RequestHeader("Authorization") String bearerToken,
        @RequestBody CreateOrderRequest request
    );

    @GetExchange("/my")
    List<OrderResponse> getMyOrders(@RequestHeader("Authorization") String bearerToken);
}
