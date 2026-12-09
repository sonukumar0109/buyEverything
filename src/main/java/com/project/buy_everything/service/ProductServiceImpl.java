package com.project.buy_everything.service;

import com.project.buy_everything.dto.ProductRequest;
import com.project.buy_everything.dto.ProductResponse;
import com.project.buy_everything.model.Product;
import com.project.buy_everything.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{

    private final ProductRepository productRepository;

    @Override
    public List<ProductResponse> getAllProducts() {
        return productRepository.findByActiveTrue().stream().map(this::mapProductResponse).collect(Collectors.toList());
    }

    @Override
    public boolean createProduct(ProductRequest productRequest) {
        Product product = new Product();
        productUpdateFromRequest(product,productRequest);
        Product savedProduct = productRepository.save(product);
        mapProductResponse(savedProduct);
        if(!productRepository.findAll().isEmpty()) {
            return true;
        }
        return false;
    }

    @Override
    public Optional<ProductResponse> updateProduct(Long id, ProductRequest productRequest){
        return productRepository.findById(id).map(
                existingProduct->{
                    productUpdateFromRequest(existingProduct,productRequest);
                    Product savedProduct = productRepository.save(existingProduct);
                    return mapProductResponse(savedProduct);
        });
    }

    @Override
    public boolean deleteProduct(Long id) {
            productRepository.deleteById(id);
          return true;
    }

    @Override
    public List<ProductResponse> searchProduct(String keyword) {
        return productRepository.searchProducts(keyword).stream().map(this::mapProductResponse).collect(Collectors.toList());
    }

    private ProductResponse mapProductResponse(Product savedProduct) {
        ProductResponse response = new ProductResponse();
        response.setId(savedProduct.getId());
        response.setName(savedProduct.getName());
        response.setActive(savedProduct.getActive());
        response.setCategory(savedProduct.getCategory());
        response.setDiscription(savedProduct.getDiscription());
        response.setPrice(savedProduct.getPrice());
        response.setStockQuantity(savedProduct.getStockQuantity());
        response.setImgUrl(savedProduct.getImgUrl());
        return response;
        
    }

    private void productUpdateFromRequest(Product product, ProductRequest productRequest) {
        product.setName(productRequest.getName());
        product.setCategory(productRequest.getCategory());
        product.setDiscription(productRequest.getDiscription());
        product.setPrice(productRequest.getPrice());
        product.setStockQuantity(productRequest.getStockQuantity());
        product.setImgUrl(productRequest.getImgUrl());
    }
}
