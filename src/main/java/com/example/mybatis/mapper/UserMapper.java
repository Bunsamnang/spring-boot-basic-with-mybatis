package com.example.mybatis.mapper;

import com.example.mybatis.dto.response.UserResponse;
import com.example.mybatis.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserResponse toUserResponse(User user){
        return UserResponse.builder()
                .id(user.getId())
                .age(user.getAge())
                .fullName(user.getFullName())
                .address(user.getAddress())
                .salary(user.getSalary())
                .build();
    }
}