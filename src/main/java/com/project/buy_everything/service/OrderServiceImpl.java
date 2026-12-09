package com.project.buy_everything.service;

import com.project.buy_everything.dto.OrderItemsDTO;
import com.project.buy_everything.dto.OrderResponse;
import com.project.buy_everything.model.*;
import com.project.buy_everything.repository.OrderRepository;
import com.project.buy_everything.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService{

    private final CartService cartService;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    @Override
    public Optional<OrderResponse> createOrder(String userId) {
        //validate the cart items
        List<CartItem>cartItems = cartService.getCart(userId);
        if(cartItems.isEmpty()){
            return Optional.empty();

        }
        //validate for user
        Optional<User>userOptional = userRepository.findById(Long.valueOf(userId));
        User user;
        if(userOptional.isEmpty()){
            return Optional.empty();
        }else{
            user = userOptional.get();
        }
        //calculate total price
        BigDecimal totalPrice=cartItems.stream().map(CartItem::getPrice).reduce(BigDecimal.ZERO,BigDecimal::add);

        //create order
        Order order = new Order();
        order.setUser(user);
        order.setOrderStatus(OrderStatus.CONFIRMED);
        order.setTotalAmount(totalPrice);
        List<OrderItems>orderItems = cartItems.stream()
                .map(item->new OrderItems(
                        null,
                item.getProduct(),
                item.getQunatity(),
                item.getPrice(),order)).toList();
        order.setItemsList(orderItems);
        Order savedOrder = orderRepository.save(order);
        //clear the cart

        cartService.clearCartByUser(userId);
        return Optional.of(mapToOrderResponse(savedOrder));
    }

    private OrderResponse mapToOrderResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getTotalAmount(),
                order.getOrderStatus(),
                order.getItemsList().stream()
                        .map(orderItems -> new OrderItemsDTO(
                                orderItems.getId(),
                                orderItems.getProduct().getId(),
                                orderItems.getQuantity(),
                                orderItems.getPrice(),
                                orderItems.getPrice().multiply(new BigDecimal(orderItems.getQuantity())))
                            ).toList(),order.getCreatedAt()
        );
    }
}
