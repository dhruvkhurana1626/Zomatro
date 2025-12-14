package com.example.Fool.Delivery.Spring.controller;

import com.example.Fool.Delivery.Spring.dto.response.MenuitemResponse;
import com.example.Fool.Delivery.Spring.exceptions.RestaurantNotFound;
import com.example.Fool.Delivery.Spring.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/restaurant")
@RequiredArgsConstructor
public class RestaurantController {

    private final RestaurantService restaurantService;

    @PostMapping
    public ResponseEntity addRestaurant(@RequestParam String name,
                                        @RequestParam String location) {
        return new ResponseEntity(restaurantService.addRestaurant(name,location),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity getAllMenuItems(@RequestParam int restaurantId){
        try{
            List<MenuitemResponse> menuitemResponseList = restaurantService.getAllMenuItems(restaurantId);
            return new ResponseEntity(menuitemResponseList,HttpStatus.OK);
        }
        catch (RestaurantNotFound e){
            return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }
}
