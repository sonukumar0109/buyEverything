package com.project.buy_everything.service;

import com.project.buy_everything.dto.CartItemRequest;
import com.project.buy_everything.model.CartItem;

import java.util.List;

public interface CartService {
    boolean addToCart(String user_id,CartItemRequest cartItemRequest);
    boolean removeFromCart(String userId,Long productId);

    List<CartItem> getCart(String userId);

    void clearCartByUser(String userId);
}
