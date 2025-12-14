package com.example.Fool.Delivery.Spring.utility.transformer;

import com.example.Fool.Delivery.Spring.dto.request.CustomerRequest;
import com.example.Fool.Delivery.Spring.dto.response.CustomerResponse;
import com.example.Fool.Delivery.Spring.model.Customer;

import java.util.ArrayList;

public class CustomerTransformer {
    public static Customer customerRequestToCustomer(CustomerRequest customerRequest) {
        return Customer.builder()
                .name(customerRequest.getName())
                .mobNo(customerRequest.getMobNo())
                .email(customerRequest.getEmail())
                .gender(customerRequest.getGender())
                .address(new ArrayList<>())
                .orderEntity(new ArrayList<>())
                .build();
    }

    public static CustomerResponse customerToCustomerResponse(Customer customer) {
        return CustomerResponse.builder()
                .name(customer.getName())
                .mobNo(customer.getMobNo())
                .build();
    }
}

