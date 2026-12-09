package com.project.buy_everything.repository;

import com.project.buy_everything.model.CartItem;
import com.project.buy_everything.model.Product;
import com.project.buy_everything.model.User;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CartRepository extends JpaRepository<CartItem,Long> {
    CartItem findByUserAndProduct(User user, Product product);
    CartItem deleteByUserAndProduct(User user, Product product);
    List<CartItem>findByUser(User user);
    @Modifying
    @Transactional
    @Query("DELETE FROM CartItem c WHERE c.user = :user")
    void clearCartByUser(@Param("user") User user);
}
