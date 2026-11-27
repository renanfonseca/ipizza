// model/MenuItem.java
package com.ipizza.menu.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "menu_items")
public class MenuItem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ItemCategory category;

    @Column(nullable = false)
    private boolean available;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @OneToMany(mappedBy = "menuItem", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<MenuItemVariant> variants = new ArrayList<>();

    public MenuItem() {}

    public MenuItem(String name, String description, ItemCategory category) {
        this.name = name;
        this.description = description;
        this.category = category;
        this.available = true;
        this.createdAt = Instant.now();
    }

    public void addVariant(MenuItemVariant variant) {
        variants.add(variant);
        variant.setMenuItem(this);
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public ItemCategory getCategory() { return category; }
    public boolean isAvailable() { return available; }
    public List<MenuItemVariant> getVariants() { return variants; }
}
