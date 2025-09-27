package com.fooddelivery.dto;

import lombok.Data;
import java.util.List;

@Data
public class OrderRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String street;
    private String city;
    private String state;
    private String zipcode;
    private String country;
    private String phone;
    private List<CartItemDto> cartItems;
    private Double subtotal;
    private Double deliveryFee;
    private Double total;
}