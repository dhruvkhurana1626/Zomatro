package com.example.Fool.Delivery.Spring.service;

import com.example.Fool.Delivery.Spring.dao.MenuItemRepository;
import com.example.Fool.Delivery.Spring.dao.RestaurantRepository;
import com.example.Fool.Delivery.Spring.dto.request.MenuItemRequest;
import com.example.Fool.Delivery.Spring.dto.response.MenuitemResponse;
import com.example.Fool.Delivery.Spring.dto.response.RestaurantResponse;
import com.example.Fool.Delivery.Spring.exceptions.RestaurantNotFound;
import com.example.Fool.Delivery.Spring.model.MenuItems;
import com.example.Fool.Delivery.Spring.model.Restaurant;
import com.example.Fool.Delivery.Spring.utility.transformer.MenuItemTransformer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MenuItemService {

    private final RestaurantRepository restaurantRepository;

    public MenuitemResponse addMenuItem(int restaurantId, MenuItemRequest menuItemRequest) {
        Optional<Restaurant> restaurantOptional = restaurantRepository.findById(restaurantId);
        if(restaurantOptional.isEmpty()){
            throw new RestaurantNotFound("Restaurant Id is invalid");
        }

        Restaurant restaurant = restaurantOptional.get();

        MenuItems menuItems = MenuItemTransformer.menuItemRequestToMenuItem(menuItemRequest);
        menuItems.getResturants().add(restaurant);

        restaurant.getMenuItemsList().add(menuItems);
        restaurantRepository.save(restaurant);

        return MenuItemTransformer.menuItemToMenuItemResponse(menuItems);
    }
}
