
package com.eecuty.marketplace.model;

import java.time.Instant;
import java.util.List;

public class Order extends AbstractEntity {
    private final String userId;
    private final List<CartItem> items;
    private final double total;
    private OrderStatus status;
    private final Instant createdAt;

    public Order(String userId, List<CartItem> items) {
        super();
        this.userId = userId;
        this.items = List.copyOf(items);
        this.total = items.stream().mapToDouble(CartItem::getTotal).sum();
        this.status = OrderStatus.CREATED;
        this.createdAt = Instant.now();
    }

    public String getUserId() { return userId; }
    public List<CartItem> getItems() { return items; }
    public double getTotal() { return total; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public Instant getCreatedAt() { return createdAt; }
}
