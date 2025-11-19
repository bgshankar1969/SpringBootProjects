package com.shaanssoft.OrderProcessing.scheduler;

import com.shaanssoft.OrderProcessing.entity.Order;
import com.shaanssoft.OrderProcessing.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderProcessScheduler {
    private final OrderRepository orderRepository;

    @Autowired
    OrderProcessScheduler(OrderRepository orderRepository){
        this.orderRepository = orderRepository;
    }

    @Scheduled(fixedDelay = 10000)
    public void processOrders() {
        System.out.println("Processing Pending Orders");

        List<Order> orders = orderRepository.findAllByStatus("PENDING");
        orders.forEach(order -> {
            order.setStatus("COMPLETED");
            orderRepository.save(order);
        });

        System.out.println("Processed {} Orders: " + orders.size());
    }


}
