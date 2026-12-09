package com.project.buy_everything.service;

import com.project.buy_everything.dto.ProductRequest;
import com.project.buy_everything.dto.ProductResponse;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    public List<ProductResponse> getAllProducts();
    public boolean createProduct(ProductRequest productRequest);
    public Optional<ProductResponse> updateProduct(Long id, ProductRequest productRequest);
    public boolean deleteProduct(Long id);
    public List<ProductResponse>searchProduct(String keyword);
}
