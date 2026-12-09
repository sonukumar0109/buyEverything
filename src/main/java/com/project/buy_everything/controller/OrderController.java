package com.project.buy_everything.controller;

import com.project.buy_everything.dto.OrderResponse;
import com.project.buy_everything.service.OrderService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/order")
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@RequestHeader("user_id")String userId){
        return orderService.createOrder(userId).map(orderResponse -> new ResponseEntity<>(orderResponse,HttpStatus.CREATED)).orElseGet(()->ResponseEntity.badRequest().build());
    }
}
