package com.example.orderservice.dto;

import lombok.Data;

@Data
public class ProductResponseDto {
    private int id;
    private String name;
    private double price;
}
