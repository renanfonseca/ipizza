package com.ipizza.order.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @Column(name = "variant_id", nullable = false)
    private UUID variantId;

    @Column(name = "item_name", nullable = false)
    private String itemName;

    @Column(name = "size_label", nullable = false)
    private String sizeLabel;

    @Column(nullable = false)
    private int quantity;

    @Column(name = "unit_price", nullable = false)
    private BigDecimal unitPrice;

    public OrderItem() {}

    public OrderItem(UUID variantId, String itemName, String sizeLabel, int quantity, BigDecimal unitPrice) {
        this.variantId = variantId;
        this.itemName = itemName;
        this.sizeLabel = sizeLabel;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public void setOrder(Order order) { this.order = order; }

    public UUID getVariantId() { return variantId; }
    public String getItemName() { return itemName; }
    public String getSizeLabel() { return sizeLabel; }
    public int getQuantity() { return quantity; }
    public BigDecimal getUnitPrice() { return unitPrice; }
}
