package com.example.grocery.dto;

import java.util.List;

public class OrderCreateRequest {

    private Long customerId;
    private List<Long> groceryItemIds;

    public OrderCreateRequest() {
    }

    public OrderCreateRequest(Long customerId, List<Long> groceryItemIds) {
        this.customerId = customerId;
        this.groceryItemIds = groceryItemIds;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public List<Long> getGroceryItemIds() {
        return groceryItemIds;
    }

    public void setGroceryItemIds(List<Long> groceryItemIds) {
        this.groceryItemIds = groceryItemIds;
    }
}
