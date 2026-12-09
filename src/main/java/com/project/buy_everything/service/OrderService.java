package com.project.buy_everything.service;

import com.project.buy_everything.dto.OrderResponse;

import java.util.Optional;

public interface OrderService {
    Optional<OrderResponse> createOrder(String userId);
}
