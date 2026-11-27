package com.ipizza.bff.client;

import com.ipizza.bff.dto.BffDtos.MenuItemResponse;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import java.util.List;

@HttpExchange("/menu")
public interface MenuClient {

    @GetExchange("/items")
    List<MenuItemResponse> getItems(@RequestParam(required = false) String category);
}
