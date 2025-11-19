package com.shaanssoft.OrderProcessing.service;

import com.shaanssoft.OrderProcessing.dto.OrderRequest;
import com.shaanssoft.OrderProcessing.entity.Order;
import com.shaanssoft.OrderProcessing.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    @Autowired
    OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order createOrder(OrderRequest orderRequest) {
        Order order = new Order();
        order.setUserEmail(orderRequest.getEmail());
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}
