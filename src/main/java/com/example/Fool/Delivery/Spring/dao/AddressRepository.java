package com.example.Fool.Delivery.Spring.dao;

import com.example.Fool.Delivery.Spring.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address,Integer> {
}
