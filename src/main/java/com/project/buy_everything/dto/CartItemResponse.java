package com.project.buy_everything.dto;

import com.project.buy_everything.model.Product;
import com.project.buy_everything.model.User;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CartItemResponse {
    private Long id;
    private User user;
    private Product product;
    private Integer Qunatity;
    private BigDecimal price;
}
