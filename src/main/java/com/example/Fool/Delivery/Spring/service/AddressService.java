package com.example.Fool.Delivery.Spring.service;

import com.example.Fool.Delivery.Spring.dao.AddressRepository;
import com.example.Fool.Delivery.Spring.dao.CustomerRepository;
import com.example.Fool.Delivery.Spring.dto.request.AddressRequest;
import com.example.Fool.Delivery.Spring.dto.response.AddressResponse;
import com.example.Fool.Delivery.Spring.exceptions.CustomerNotFound;
import com.example.Fool.Delivery.Spring.model.Address;
import com.example.Fool.Delivery.Spring.model.Customer;
import com.example.Fool.Delivery.Spring.utility.transformer.AddressTransformer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final CustomerRepository customerRepository;
    private final AddressRepository addressRepository;

    public AddressResponse addAddress(int customerId, AddressRequest addressRequest) {
        Optional<Customer> optionalCustomer = customerRepository.findById(customerId);
        if(optionalCustomer.isEmpty()){
            throw new CustomerNotFound("Customer Id is Not Valid");
        }

        Customer customer = optionalCustomer.get();

        Address address = AddressTransformer.addressRequestToAddress(addressRequest);

        address.setCustomer(customer);
        customer.getAddress().add(address);

        customerRepository.save(customer);

        return AddressTransformer.addressToAddressResponse(address);
    }
}
