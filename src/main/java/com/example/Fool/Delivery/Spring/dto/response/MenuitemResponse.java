package com.example.Fool.Delivery.Spring.dto.response;

import com.example.Fool.Delivery.Spring.utility.enums.FoodCategory;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class MenuitemResponse {

        private String name;

        private int price;

        private boolean isVeg;

        private FoodCategory foodCategory;
}
