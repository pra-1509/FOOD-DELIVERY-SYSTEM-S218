package com.fooddelivery.dto;

import lombok.Data;

@Data
public class CartItemDto {
    private Long foodId;
    private Integer quantity;
}