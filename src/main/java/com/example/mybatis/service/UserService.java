package com.example.mybatis.service;

import com.example.mybatis.dto.request.UserRequest;
import com.example.mybatis.dto.response.UserResponse;
import com.example.mybatis.model.User;

import java.util.List;

public interface UserService  {
    List<UserResponse> getUser();

    UserResponse createUser(UserRequest user);

    UserResponse updateUser(Long id, UserRequest userRequest);

    UserResponse getUserById(Integer id);
}