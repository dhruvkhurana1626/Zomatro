package com.example.Fool.Delivery.Spring.controller;

import com.example.Fool.Delivery.Spring.dto.request.MenuItemRequest;
import com.example.Fool.Delivery.Spring.dto.response.MenuitemResponse;
import com.example.Fool.Delivery.Spring.service.MenuItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/menuitems")
@RequiredArgsConstructor
public class MenuItemController {

    private final MenuItemService menuItemService;

    @PostMapping
    public ResponseEntity addMenuItem(@RequestParam int restaurantId,
                                      @RequestBody MenuItemRequest menuItemRequest){
        try{
            MenuitemResponse menuitemResponse = menuItemService.addMenuItem(restaurantId,menuItemRequest);
            return new ResponseEntity(menuitemResponse, HttpStatus.CREATED);
        }
        catch (Exception e){
            return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }

}
