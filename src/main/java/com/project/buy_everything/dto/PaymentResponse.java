package com.project.buy_everything.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PaymentResponse {

    private Long orderId;
    private String razorpayOrderId;
    private String razorpayKey;
    private Long amount;
    private String currency;
}