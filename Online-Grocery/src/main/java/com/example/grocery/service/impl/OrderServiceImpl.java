package com.example.grocery.service.impl;

import com.example.grocery.dto.OrderCreateRequest;
import com.example.grocery.dto.OrderDto;
import com.example.grocery.entity.Customer;
import com.example.grocery.entity.GroceryItem;
import com.example.grocery.entity.Order;
import com.example.grocery.entity.OrderItem;
import com.example.grocery.repository.CustomerRepository;
import com.example.grocery.repository.GroceryItemRepository;
import com.example.grocery.repository.OrderRepository;
import com.example.grocery.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final GroceryItemRepository groceryItemRepository;

    public OrderServiceImpl(OrderRepository orderRepository, CustomerRepository customerRepository, GroceryItemRepository groceryItemRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.groceryItemRepository = groceryItemRepository;
    }

    @Override
    public List<OrderDto> getAllOrders() {
        List<Order> orders = orderRepository.findAll();
        List<OrderDto> dtos = new ArrayList<>();
        for (Order order : orders) {
            dtos.add(convertToDto(order));
        }
        return dtos;
    }

    @Override
    public OrderDto getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
        return convertToDto(order);
    }

    @Override
    public OrderDto createOrder(OrderCreateRequest request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + request.getCustomerId()));

        Order order = new Order();
        order.setCustomer(customer);
        order.setOrderItems(new ArrayList<>());

        for (Long itemId : request.getGroceryItemIds()) {
            GroceryItem item = groceryItemRepository.findById(itemId)
                    .orElseThrow(() -> new RuntimeException("Item not found with id: " + itemId));

            OrderItem orderItem = new OrderItem();
            orderItem.setGroceryItem(item);
            orderItem.setOrder(order);
            order.getOrderItems().add(orderItem);
        }

        Order savedOrder = orderRepository.save(order);
        return convertToDto(savedOrder);
    }

    @Override
    public OrderDto updateOrder(Long id, OrderCreateRequest request) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + request.getCustomerId()));

        order.setCustomer(customer);
        order.getOrderItems().clear();

        for (Long itemId : request.getGroceryItemIds()) {
            GroceryItem item = groceryItemRepository.findById(itemId)
                    .orElseThrow(() -> new RuntimeException("Item not found with id: " + itemId));

            OrderItem orderItem = new OrderItem();
            orderItem.setGroceryItem(item);
            orderItem.setOrder(order);
            order.getOrderItems().add(orderItem);
        }

        Order updatedOrder = orderRepository.save(order);
        return convertToDto(updatedOrder);
    }

    @Override
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }

    private OrderDto convertToDto(Order order) {
        OrderDto dto = new OrderDto();
        dto.setId(order.getId());
        dto.setCustomerId(order.getCustomer().getId());

        List<Long> itemIds = new ArrayList<>();
        order.getOrderItems().forEach(oi -> itemIds.add(oi.getGroceryItem().getId()));
        dto.setGroceryItemIds(itemIds);

        return dto;
    }
}
