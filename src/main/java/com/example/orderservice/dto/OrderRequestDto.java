package com.example.orderservice.dto;

import lombok.Data;

@Data
public class OrderRequestDto {

    private int productId;
    private String customerEmail;
}
