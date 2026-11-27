package com.ipizza.menu.service;

import com.ipizza.menu.dto.*;
import com.ipizza.menu.model.ItemCategory;
import com.ipizza.menu.model.MenuItem;
import com.ipizza.menu.model.MenuItemVariant;
import com.ipizza.menu.repository.MenuItemRepository;
import com.ipizza.menu.repository.MenuItemVariantRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.UUID;

@Service
public class MenuService {

    private final MenuItemRepository itemRepository;
    private final MenuItemVariantRepository variantRepository;

    public MenuService(MenuItemRepository itemRepository, MenuItemVariantRepository variantRepository) {
        this.itemRepository = itemRepository;
        this.variantRepository = variantRepository;
    }

    public List<MenuItemResponse> listAvailable(ItemCategory category) {
        var items = (category != null)
                ? itemRepository.findAllByCategoryAndAvailableTrue(category)
                : itemRepository.findAllByAvailableTrue();

        return items.stream().map(MenuItemResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public VariantDetailResponse findVariantById(UUID variantId) {
        return variantRepository.findById(variantId)
                .map(VariantDetailResponse::from)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Variação não encontrada no cardápio."));
    }

    @Transactional
    public MenuItemResponse create(MenuItemRequest request) {
        if (itemRepository.existsByNameIgnoreCase(request.name())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Já existe um item com esse nome no cardápio.");
        }

        var item = new MenuItem(request.name(), request.description(), request.category());
        for (var v : request.variants()) {
            item.addVariant(new MenuItemVariant(v.sizeLabel(), v.price()));
        }

        return MenuItemResponse.from(itemRepository.save(item));
    }
}
