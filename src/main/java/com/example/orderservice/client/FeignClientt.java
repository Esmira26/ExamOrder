package com.example.orderservice.client;

import com.example.orderservice.dto.ProductResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "product-service", url = "http://localhost:8081/api/products")
public interface FeignClientt {

    @GetMapping("/{id}")
    ProductResponseDto getProductById(@PathVariable int id);
}
