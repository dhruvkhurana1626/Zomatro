package com.example.Fool.Delivery.Spring.model;

import com.example.Fool.Delivery.Spring.utility.enums.FoodCategory;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class MenuItems {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Column
    private int price;

    @Column
    private boolean isVeg;

    @Column
    @Enumerated(EnumType.STRING)
    FoodCategory foodCategory;

    @OneToMany(mappedBy = "menuItems")
    @JsonIgnore
    List<OrderItems> orderItemsList;

    @ManyToMany
    @JsonIgnore
    private List<Restaurant> resturants;

}
