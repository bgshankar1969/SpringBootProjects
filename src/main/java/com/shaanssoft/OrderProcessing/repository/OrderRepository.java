package com.shaanssoft.OrderProcessing.repository;

import com.shaanssoft.OrderProcessing.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {
    public List<Order> findAllByStatus(String status);
}
