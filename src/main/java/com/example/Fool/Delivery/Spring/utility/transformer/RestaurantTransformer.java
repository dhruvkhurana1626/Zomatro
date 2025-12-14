package com.example.Fool.Delivery.Spring.utility.transformer;

import com.example.Fool.Delivery.Spring.dto.response.RestaurantResponse;
import com.example.Fool.Delivery.Spring.model.Restaurant;

import java.sql.Date;

public class RestaurantTransformer {
    public static RestaurantResponse restaurantToRestauranResponse(Restaurant restaurant) {
        return RestaurantResponse.builder()
                .name(restaurant.getName())
                .location(restaurant.getLocation())
                .isOpen(restaurant.isOpen())
                .registeredAt((Date) restaurant.getCreatedAt())
                .build();
    }
}
