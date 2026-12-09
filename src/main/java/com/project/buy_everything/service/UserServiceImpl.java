package com.project.buy_everything.service;

import com.project.buy_everything.dto.AddressDTO;
import com.project.buy_everything.dto.UserRequest;
import com.project.buy_everything.dto.UserResponse;
import com.project.buy_everything.model.Address;
import com.project.buy_everything.model.User;
import com.project.buy_everything.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {


    UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<UserResponse> getAllUsers() {
        List<User>userList = userRepository.findAll();
        if(userList.isEmpty()){
            return List.of();
        }
        return userRepository.findAll().stream().map(this::mapToUserResponse).collect(Collectors.toList());
    }

    @Override
    public boolean createUser(UserRequest userRequest) {
        User user = new User();
        userUpdateFromRequest(user,userRequest);
        userRepository.save(user);
        if(!userRepository.findAll().isEmpty()) {
            return true;
        }
        return false;
    }

    @Override
    public boolean updateUser(UserRequest userRequest, Long id) {
        Optional<User>user1=userRepository.findById(id);
        if (user1.isPresent()){
            User user2 = user1.get();
            userUpdateFromRequest(user2,userRequest);
            userRepository.save(user2);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteUserById(Long id) {
        if(userRepository.findById(id).isPresent()){
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private void userUpdateFromRequest(User user, UserRequest userRequest){

        user.setEmail(userRequest.getEmail());
        user.setName(userRequest.getName());
        user.setNumber(userRequest.getNumber());
        if(userRequest.getAddress()!=null){
            Address address = new Address();
            address.setCity(userRequest.getAddress().getCity());
            address.setCountry(userRequest.getAddress().getCountry());
            address.setState(userRequest.getAddress().getState());
            address.setZipCode(userRequest.getAddress().getZipCode());
            user.setAddress(address);
        }

    }
    private UserResponse mapToUserResponse(User user){
        UserResponse userResponse = new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setEmail(user.getEmail());
        userResponse.setName(user.getName());
        userResponse.setNumber(user.getNumber());
        userResponse.setRole(user.getRole());
        if(user.getAddress()!=null){
            AddressDTO addressDTO = new AddressDTO();
            addressDTO.setCity(user.getAddress().getCity());
            addressDTO.setCountry(user.getAddress().getCountry());
            addressDTO.setState(user.getAddress().getState());
            addressDTO.setZipCode(user.getAddress().getZipCode());
            userResponse.setAddress(addressDTO);
        }
        return userResponse;
    }
}
