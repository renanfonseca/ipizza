package com.ipizza.menu.controller;

import com.ipizza.menu.dto.*;
import com.ipizza.menu.model.ItemCategory;
import com.ipizza.menu.service.MenuService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/menu")
public class MenuController {

    private final MenuService service;

    public MenuController(MenuService service) {
        this.service = service;
    }

    @GetMapping("/items")
    public ResponseEntity<List<MenuItemResponse>> listAll(@RequestParam(required = false) ItemCategory category) {
        return ResponseEntity.ok(service.listAvailable(category));
    }

    @GetMapping("/variants/{variantId}")
    public ResponseEntity<VariantDetailResponse> getVariant(@PathVariable UUID variantId) {
        return ResponseEntity.ok(service.findVariantById(variantId));
    }

    @PostMapping("/items")
    public ResponseEntity<MenuItemResponse> create(@Valid @RequestBody MenuItemRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }
}
