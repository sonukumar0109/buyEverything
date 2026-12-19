package com.project.buy_everything.service;

import com.project.buy_everything.dto.OrderResponse;
import com.project.buy_everything.dto.PaymentResponse;
import com.project.buy_everything.dto.VerifyPaymentRequest;

import java.util.Optional;

public interface OrderService {
    Optional<PaymentResponse> createOrder(String userId);
    boolean verifyPayment(String userId, VerifyPaymentRequest request);
}
