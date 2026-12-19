package com.project.buy_everything.controller;

import com.project.buy_everything.dto.OrderResponse;
import com.project.buy_everything.dto.PaymentResponse;
import com.project.buy_everything.dto.VerifyPaymentRequest;
import com.project.buy_everything.service.OrderService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/order")
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestHeader("user_id") String userId) {
        Optional<PaymentResponse> paymentResponse = orderService.createOrder(userId);
        if (paymentResponse.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("No cart items were found for this user. Verify the user ID and add products to the cart before paying.");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentResponse.get());
    }

    // Verify Razorpay payment
    @PostMapping("/verify-payment")
    public ResponseEntity<?> verifyPayment(
            @RequestHeader("user_id") String userId,
            @RequestBody VerifyPaymentRequest request) {

        boolean verified = orderService.verifyPayment(
                userId, request
        );

        if (verified) {
            return ResponseEntity.ok("Payment successful");
        }

        return ResponseEntity.badRequest()
                .body("Payment verification failed");
    }
}
