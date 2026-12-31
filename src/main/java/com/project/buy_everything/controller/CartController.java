package com.project.buy_everything.controller;

import com.project.buy_everything.dto.CartItemRequest;
import com.project.buy_everything.model.CartItem;
import com.project.buy_everything.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @GetMapping("/get")
    public ResponseEntity<List>getAllCartItems(@RequestHeader("user_Id")String user_id){
        return new ResponseEntity<>(cartService.getCart(user_id),HttpStatus.FOUND);
    }

    @PostMapping("/create")
    public ResponseEntity<String>addToCart(@RequestHeader("user_Id")String user_id, @RequestBody CartItemRequest request){
        if(!cartService.addToCart(user_id,request)){
                return ResponseEntity.badRequest().body("Product is out of stock");
        }
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String>removeFromCart(@RequestHeader("user_Id")String user_id,@PathVariable Long id){
        if(!cartService.removeFromCart(user_id,id)){
            return ResponseEntity.badRequest().body("Nothing found in cart");
        }
        return ResponseEntity.status(HttpStatus.OK).build();
    }


}
