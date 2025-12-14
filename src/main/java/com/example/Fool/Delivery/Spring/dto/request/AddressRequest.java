package com.example.Fool.Delivery.Spring.dto.request;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class AddressRequest {
    private String houseNo;
    private String city;
    private String state;
    private int pinCode;
}
