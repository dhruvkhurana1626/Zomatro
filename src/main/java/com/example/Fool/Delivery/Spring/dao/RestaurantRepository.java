package com.example.Fool.Delivery.Spring.dao;

import com.example.Fool.Delivery.Spring.model.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestaurantRepository extends JpaRepository<Restaurant,Integer> {
}
