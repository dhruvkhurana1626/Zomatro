package com.example.Fool.Delivery.Spring.dao;

import com.example.Fool.Delivery.Spring.model.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<OrderEntity,String> {
}
