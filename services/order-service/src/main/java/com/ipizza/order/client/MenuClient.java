package com.ipizza.order.client;

import com.ipizza.order.dto.OrderDtos.MenuVariantResponse;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import java.util.UUID;

@HttpExchange("/menu")
public interface MenuClient {

    @GetExchange("/variants/{variantId}")
    MenuVariantResponse getVariantById(
        @RequestHeader("Authorization") String bearerToken,
        @PathVariable UUID variantId
    );
}
