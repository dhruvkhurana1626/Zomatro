package com.example.Fool.Delivery.Spring.dto.request;

import com.example.Fool.Delivery.Spring.utility.enums.FoodCategory;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class MenuItemRequest {

    private String name;

    private int price;

    private boolean veg;

    FoodCategory foodCategory;

}
