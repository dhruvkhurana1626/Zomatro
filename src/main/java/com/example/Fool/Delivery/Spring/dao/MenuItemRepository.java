package com.example.Fool.Delivery.Spring.dao;

import com.example.Fool.Delivery.Spring.model.MenuItems;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuItemRepository extends JpaRepository<MenuItems,Integer> {
}
