package com.project.buy_everything.controller;

import com.project.buy_everything.dto.UserRequest;
import com.project.buy_everything.dto.UserResponse;
import com.project.buy_everything.service.UserService;
import com.project.buy_everything.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<List<UserResponse>>getAllUsers(){
       return new ResponseEntity<>(userService.getAllUsers(),HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<String>createUser(@RequestBody UserRequest userRequest) {
        if(userService.createUser(userRequest)){
            return ResponseEntity.ok("user Created Successfully");
        }
        return new ResponseEntity<>("Not Created",HttpStatus.NO_CONTENT);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateUser(@RequestBody UserRequest userRequest, @PathVariable Long id) {
        if(userService.updateUser(userRequest,id)){
            return ResponseEntity.ok("user update Successfully");
        }else{
            return new ResponseEntity<>("Not updated",HttpStatus.NO_CONTENT);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String>deleteUser(@PathVariable Long id) {
        if(userService.deleteUserById(id)){
            return ResponseEntity.ok("user deleted Successfully");
        }else {
            return new ResponseEntity<>("Not deleted",HttpStatus.NO_CONTENT);
        }
    }

}
