package com.example.Fool.Delivery.Spring.service;

import com.example.Fool.Delivery.Spring.dao.RestaurantRepository;
import com.example.Fool.Delivery.Spring.dto.response.MenuitemResponse;
import com.example.Fool.Delivery.Spring.dto.response.RestaurantResponse;
import com.example.Fool.Delivery.Spring.exceptions.RestaurantNotFound;
import com.example.Fool.Delivery.Spring.model.MenuItems;
import com.example.Fool.Delivery.Spring.model.Restaurant;
import com.example.Fool.Delivery.Spring.utility.transformer.MenuItemTransformer;
import com.example.Fool.Delivery.Spring.utility.transformer.RestaurantTransformer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    public RestaurantResponse addRestaurant(String name, String location) {
        Restaurant restaurant = Restaurant.builder()
                .name(name)
                .location(location)
                .isOpen(true)
                .menuItemsList(new ArrayList<>())
                .build();

        Restaurant savedRestaurant = restaurantRepository.save(restaurant);
        return RestaurantTransformer.restaurantToRestauranResponse(savedRestaurant);
    }

    public List<MenuitemResponse> getAllMenuItems(int restaurantId) {
        Optional<Restaurant> optionalRestaurant = restaurantRepository.findById(restaurantId);
        if(optionalRestaurant.isEmpty()){
            throw new RestaurantNotFound("Restaurant Id is not valid");
        }

        Restaurant restaurant = optionalRestaurant.get();

        List<MenuItems> menuItemsList = restaurant.getMenuItemsList();
        List<MenuitemResponse> menuitemResponseList = new ArrayList<>();
        for(MenuItems menuItems : menuItemsList){
            menuitemResponseList.add(MenuItemTransformer.menuItemToMenuItemResponse(menuItems));
        }

        return menuitemResponseList;
    }
}

