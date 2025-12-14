package com.example.Fool.Delivery.Spring.controller;

import com.example.Fool.Delivery.Spring.dto.request.AddressRequest;
import com.example.Fool.Delivery.Spring.dto.response.AddressResponse;
import com.example.Fool.Delivery.Spring.exceptions.CustomerNotFound;
import com.example.Fool.Delivery.Spring.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/address")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @PostMapping
    public ResponseEntity addAddress(@RequestParam int customerId,
                                     @RequestBody AddressRequest addressRequest){
        try {
            AddressResponse addressResponse = addressService.addAddress(customerId,addressRequest);
            return new ResponseEntity(addressResponse, HttpStatus.OK);
        } catch (CustomerNotFound e) {
            return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }
}
