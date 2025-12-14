package com.example.Fool.Delivery.Spring.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class OrderItems {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private int quantity;

    @ManyToOne
    @JoinColumn(name="order_id")
    private OrderEntity orderEntity;

    @ManyToOne
    @JoinColumn(name="menu_id")
    MenuItems menuItems;
}
