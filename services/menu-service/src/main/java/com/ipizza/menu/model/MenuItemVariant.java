// model/MenuItemVariant.java
package com.ipizza.menu.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "menu_item_variants")
public class MenuItemVariant {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "menu_item_id", nullable = false)
    private MenuItem menuItem;

    @Column(name = "size_label", nullable = false)
    private String sizeLabel;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(nullable = false)
    private boolean available;

    public MenuItemVariant() {}

    public MenuItemVariant(String sizeLabel, BigDecimal price) {
        this.sizeLabel = sizeLabel;
        this.price = price;
        this.available = true;
    }

    public void setMenuItem(MenuItem menuItem) { this.menuItem = menuItem; }

    public UUID getId() { return id; }
    public MenuItem getMenuItem() { return menuItem; }
    public String getSizeLabel() { return sizeLabel; }
    public BigDecimal getPrice() { return price; }
    public boolean isAvailable() { return available; }
}
