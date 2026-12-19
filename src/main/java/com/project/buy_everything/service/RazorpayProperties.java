
package com.project.buy_everything.service;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "razorpay")
public class RazorpayProperties {

    private Key key = new Key();

    private Webhook webhook = new Webhook();

    @Data
    public static class Key {
        private String id;
        private String secret;
    }

    @Data
    public static class Webhook {
        private String secret;
    }
}
