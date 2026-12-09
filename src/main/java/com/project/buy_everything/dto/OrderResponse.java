package com.project.buy_everything.dto;

import com.project.buy_everything.model.OrderItems;
import com.project.buy_everything.model.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
public class OrderResponse {
    private Long id;
    private BigDecimal totalAmount;
    private OrderStatus status;
    private List<OrderItemsDTO> itemsList;
    private LocalDateTime createdAt;
}
