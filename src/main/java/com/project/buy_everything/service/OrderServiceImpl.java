package com.project.buy_everything.service;

import com.project.buy_everything.dto.OrderItemsDTO;
import com.project.buy_everything.dto.OrderResponse;
import com.project.buy_everything.dto.PaymentResponse;
import com.project.buy_everything.dto.VerifyPaymentRequest;
import com.project.buy_everything.model.*;
import com.project.buy_everything.repository.OrderRepository;
import com.project.buy_everything.repository.UserRepository;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.json.JSONObject;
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
    private final RazorpayClient razorpayClient;
    private final RazorpayProperties razorpayProperties;

    @Override
    @Transactional
    public Optional<PaymentResponse> createOrder(String userId) {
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
        try{
        Order order = new Order();
        order.setUser(user);
        order.setOrderStatus(OrderStatus.PENDING);
        order.setTotalAmount(totalPrice);
        List<OrderItems>orderItems = cartItems.stream()
                .map(item->new OrderItems(
                        null,
                item.getProduct(),
                item.getQunatity(),
                item.getPrice(),order)).toList();
        order.setItemsList(orderItems);
        Order savedOrder = orderRepository.save(order);
        // Convert amount into paise
        long amountInPaise = totalPrice
                .movePointRight(2)
                .longValueExact();
        // Create Razorpay order

        JSONObject options = new JSONObject();

        options.put("amount", amountInPaise);
        options.put("currency", "INR");
        options.put("receipt", "order_" + savedOrder.getId());

        com.razorpay.Order razorpayOrder =
                razorpayClient.orders.create(options);

        //clear the cart
        //cartService.clearCartByUser(userId);
        // Save Razorpay order ID
        savedOrder.setRazorpayOrderId(
                razorpayOrder.get("id")
        );

        orderRepository.save(savedOrder);

        return Optional.of(new PaymentResponse(
                savedOrder.getId(),
                razorpayOrder.get("id"),
                razorpayProperties.getKey().getId(),
                amountInPaise,
                "INR"
        ));

    } catch (RazorpayException e) {
        throw new RuntimeException(
                "Unable to create Razorpay order", e
        );
    }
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

    public boolean verifyPayment(
            String userId,
            VerifyPaymentRequest request
    ) {

        try {
            // Verify Razorpay signature
            JSONObject options = new JSONObject();

            options.put("razorpay_order_id",
                    request.getRazorpayOrderId());

            options.put("razorpay_payment_id",
                    request.getRazorpayPaymentId());

            options.put("razorpay_signature",
                    request.getRazorpaySignature());

            boolean isValid = Utils.verifyPaymentSignature(
                    options,
                    razorpayProperties.getKey().getSecret()
            );

            if (!isValid) {
                return false;
            }

            // Fetch database order
            Order order = orderRepository.findById(
                    request.getOrderId()
            ).orElseThrow(() ->
                    new RuntimeException("Order not found"));

            // Validate ownership
            if (!order.getUser().getId()
                    .equals(Long.valueOf(userId))) {
                throw new RuntimeException("Unauthorized order");
            }

            // Validate Razorpay order ID
            if (!request.getRazorpayOrderId()
                    .equals(order.getRazorpayOrderId())) {
                throw new RuntimeException("Invalid Razorpay order");
            }

            // Prevent duplicate confirmation
            if (order.getOrderStatus() == OrderStatus.CONFIRMED) {
                return true;
            }

            // Update payment details
            order.setRazorpayPaymentId(
                    request.getRazorpayPaymentId()
            );

            order.setOrderStatus(OrderStatus.CONFIRMED);

            orderRepository.save(order);

            // Clear cart only after successful verification
            cartService.clearCartByUser(userId);

            return true;

        } catch (RazorpayException e) {
            throw new RuntimeException(
                    "Payment verification failed", e
            );
        }
    }
}
