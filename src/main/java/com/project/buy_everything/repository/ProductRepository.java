package com.project.buy_everything.repository;

import com.project.buy_everything.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long> {
    List<Product> findByActiveTrue();
    @Query("SELECT p from Product p where p.active=true AND p.stockQuantity>0 AND lower(p.name) like lower(concat('%',:keyword,'%'))")
    List<Product>searchProducts(@Param("keyword") String keyword);
}
