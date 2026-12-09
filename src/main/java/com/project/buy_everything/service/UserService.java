package com.project.buy_everything.service;

import com.project.buy_everything.dto.UserRequest;
import com.project.buy_everything.dto.UserResponse;
import com.project.buy_everything.model.User;

import java.util.List;

public interface UserService {

    public List<UserResponse> getAllUsers();
    public boolean createUser(UserRequest userRequest);
    public boolean updateUser(UserRequest userRequest,Long id);
    public boolean deleteUserById(Long id);

}
