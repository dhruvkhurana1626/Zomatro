package com.example.Fool.Delivery.Spring.utility.transformer;

import com.example.Fool.Delivery.Spring.dto.request.MenuItemRequest;
import com.example.Fool.Delivery.Spring.dto.response.MenuitemResponse;
import com.example.Fool.Delivery.Spring.model.MenuItems;

import java.util.ArrayList;

public class MenuItemTransformer {

    public static MenuItems menuItemRequestToMenuItem(MenuItemRequest menuItemRequest){
        return MenuItems.builder()
                .name(menuItemRequest.getName())
                .price(menuItemRequest.getPrice())
                .isVeg(menuItemRequest.isVeg())
                .foodCategory(menuItemRequest.getFoodCategory())
                .orderItemsList(new ArrayList<>())
                .resturants(new ArrayList<>())
                .build();
    }

    public static MenuitemResponse menuItemToMenuItemResponse(MenuItems menuItems){
        return MenuitemResponse.builder()
                .name(menuItems.getName())
                .price(menuItems.getPrice())
                .isVeg(menuItems.isVeg())
                .foodCategory(menuItems.getFoodCategory())
                .build();
    }
}
