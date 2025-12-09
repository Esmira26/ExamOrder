package com.example.orderservice.controller;

import com.example.orderservice.client.FeignClientt;
import com.example.orderservice.dto.OrderRequestDto;
import com.example.orderservice.dto.OrderResponseDto;
import com.example.orderservice.dto.ProductResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@Slf4j
@RequiredArgsConstructor
public class OrderController {

    private final FeignClientt feignClient;

    @PostMapping("/send-email")
    public OrderResponseDto createOrder(@RequestBody OrderRequestDto requestDto){
        log.info("Received order request for productId={}", requestDto.getProductId());

        try {
            log.info("Calling Product Service for productId={}", requestDto.getProductId());
            ProductResponseDto product = feignClient.getProductById(requestDto.getProductId());

            return new OrderResponseDto("Order received for productId=" + product.getId());
        } catch (Exception e) {
            log.error("Error while calling Product Service for productId={}", requestDto.getProductId(), e);
            throw new IllegalArgumentException("Product not found");
        }
    }

}
