package com.example.grocery.service;

import com.example.grocery.dto.OrderCreateRequest;
import com.example.grocery.dto.OrderItemRequest;
import com.example.grocery.dto.OrderDto;
import java.util.List;

public interface OrderService {

    List<OrderDto> getAllOrders();

    OrderDto getOrderById(Long id);

    OrderDto createOrder(OrderCreateRequest orderCreateRequest);

    OrderDto updateOrder(Long id, OrderCreateRequest orderCreateRequest);

    void deleteOrder(Long id);
}
