package com.example.Fool.Delivery.Spring.exceptions;

public class RestaurantNotFound extends RuntimeException {
    public RestaurantNotFound(String message) {
        super(message);
    }
}
