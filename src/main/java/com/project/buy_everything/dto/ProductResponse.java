package com.project.buy_everything.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductResponse {
    private Long id;
    private String name;
    private String discription;
    private BigDecimal price;
    private Integer stockQuantity;
    private String Category;
    private String imgUrl;
    private Boolean active;
}
