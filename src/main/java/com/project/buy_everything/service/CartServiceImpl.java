package com.project.buy_everything.service;

import com.project.buy_everything.dto.CartItemRequest;
import com.project.buy_everything.model.CartItem;
import com.project.buy_everything.model.Product;
import com.project.buy_everything.model.User;
import com.project.buy_everything.repository.CartRepository;
import com.project.buy_everything.repository.ProductRepository;
import com.project.buy_everything.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CartServiceImpl implements CartService{

    private final ProductRepository productRepository;
    private final CartRepository cartRepository;
    private final UserRepository userRepository;

    @Override
    public boolean   addToCart(String user_id, CartItemRequest cartItemRequest) {
        Optional<Product>productOpt=productRepository.findById(cartItemRequest.getProductId());
        if(productOpt.isEmpty()){
            return false;
        }
        Product product = productOpt.get();
        if(product.getStockQuantity() < cartItemRequest.getQunatity()){
            return false;
        }
        Optional<User>useropt=userRepository.findById(Long.valueOf(user_id));
        if(useropt.isEmpty())
            return false;

        User user = useropt.get();
        CartItem exitCartItem = cartRepository.findByUserAndProduct(user,product);
        if(exitCartItem!=null){
            Integer updatedQnt=exitCartItem.getQunatity();
            BigDecimal updatedPrice =exitCartItem.getPrice();

            //Update quantity
            updatedQnt = updatedQnt + cartItemRequest.getQunatity();
            exitCartItem.setQunatity(updatedQnt);
            updatedPrice = updatedPrice.add(product.getPrice().multiply(BigDecimal.valueOf(cartItemRequest.getQunatity())));
            exitCartItem.setPrice(updatedPrice);
            cartRepository.save(exitCartItem);

        }else{
            CartItem cartItem  =new CartItem();
            cartItem.setUser(user);
            cartItem.setProduct(product);
            cartItem.setQunatity(cartItemRequest.getQunatity());
            cartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(cartItemRequest.getQunatity())));
            cartRepository.save(cartItem);
            cartRepository.save(cartItem);
        }
        return true;
    }

    @Override
    public boolean removeFromCart(String userId,Long productId) {
        Optional<Product>productOpt=productRepository.findById(productId);
        Optional<User>useropt=userRepository.findById(Long.valueOf(userId));
        if(useropt.isPresent() && productOpt.isPresent()){
            cartRepository.deleteByUserAndProduct(useropt.get(),productOpt.get());
            return true;
        }
        return false;
    }

    @Override
    public List<CartItem> getCart(String userId) {
        return userRepository.findById(Long.valueOf(userId)).map(cartRepository::findByUser).orElseGet(List::of);
    }

    @Override
    public void clearCartByUser(String userId) {
        userRepository.findById(Long.valueOf(userId)).ifPresent(cartRepository::clearCartByUser);
    }
}
