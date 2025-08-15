package com.example.grocery.dto;

import java.time.LocalDate;
import java.util.List;

public class OrderResponse {
    private Long id;
    private Long customerId;
    private List<Long> groceryItemIds;
    private LocalDate orderDate;
    private double totalPrice;

    public OrderResponse() {
    }

    public OrderResponse(Long id, Long customerId, List<Long> groceryItemIds, LocalDate orderDate, double totalPrice) {
        this.id = id;
        this.customerId = customerId;
        this.groceryItemIds = groceryItemIds;
        this.orderDate = orderDate;
        this.totalPrice = totalPrice;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public List<Long> getGroceryItemIds() { return groceryItemIds; }
    public void setGroceryItemIds(List<Long> groceryItemIds) { this.groceryItemIds = groceryItemIds; }

    public LocalDate getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }

    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
}
