package com.ipizza.bff.controller;

import com.ipizza.bff.client.MenuClient;
import com.ipizza.bff.dto.BffDtos.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/bff/menu")
public class MenuBffController {

    private final MenuClient menuClient;

    public MenuBffController(MenuClient menuClient) {
        this.menuClient = menuClient;
    }

    @GetMapping("/home")
    public ResponseEntity<HomeMenuResponse> getHomeMenu() {
        List<MenuItemResponse> allItems = menuClient.getItems(null);

        var pizzas = allItems.stream().filter(i -> "PIZZA".equals(i.category())).toList();
        var drinks = allItems.stream().filter(i -> "DRINK".equals(i.category())).toList();
        var others = allItems.stream().filter(i -> !"PIZZA".equals(i.category()) && !"DRINK".equals(i.category())).toList();

        return ResponseEntity.ok(new HomeMenuResponse(pizzas, drinks, others));
    }
}
