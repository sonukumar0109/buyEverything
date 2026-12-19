package com.project.buy_everything.service;

import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class RazorpayConfig {

    private final RazorpayProperties properties;

    @Bean
    public RazorpayClient razorpayClient() throws RazorpayException {

        String keyId = properties.getKey().getId();
        String keySecret = properties.getKey().getSecret();

        if (keyId == null || keyId.isBlank()) {
            throw new IllegalStateException("Razorpay Key ID is missing");
        }

        if (keySecret == null || keySecret.isBlank()) {
            throw new IllegalStateException("Razorpay Key Secret is missing");
        }

        return new RazorpayClient(
                keyId.trim(),
                keySecret.trim()
        );
    }
}