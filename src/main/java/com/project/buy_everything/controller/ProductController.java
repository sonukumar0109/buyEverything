package com.project.buy_everything.controller;

import com.project.buy_everything.dto.ProductRequest;
import com.project.buy_everything.dto.ProductResponse;
import com.project.buy_everything.repository.ProductRepository;
import com.project.buy_everything.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequiredArgsConstructor
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;
    private final ProductRepository productRepository;

    @GetMapping("/get")
    public ResponseEntity<List<ProductResponse>>getAllProducts(){
        return new ResponseEntity<>(productService.getAllProducts(),HttpStatus.OK);
    }
    @PostMapping("/create")
    public ResponseEntity<String> createProduct(@RequestBody ProductRequest productRequest) {
        if(productService.createProduct(productRequest)){
            return ResponseEntity.ok("Product Created Successfully");
        }
        return new ResponseEntity<>("Not Created", HttpStatus.NO_CONTENT);
    }
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse>updateProduct(@PathVariable Long id,@RequestBody ProductRequest productRequest){
        return productService.updateProduct(id,productRequest).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String>deleteProductById(@PathVariable Long id) {
        if(productService.deleteProduct(id)) {
            return ResponseEntity.ok("Product Deleted Successfully");
        }else {
            return ResponseEntity.ok("Not deleted");
        }
    }

    @GetMapping("/search")
    public  ResponseEntity<List<ProductResponse>>searchProduct(@RequestParam String keyword){
        return  ResponseEntity.ok(productService.searchProduct(keyword));
    }


}
