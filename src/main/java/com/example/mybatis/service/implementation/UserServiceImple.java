package com.example.mybatis.service.implementation;

import com.example.mybatis.dto.request.UserRequest;
import com.example.mybatis.dto.response.UserResponse;
import com.example.mybatis.mapper.UserMapper;
import com.example.mybatis.model.User;
import com.example.mybatis.repository.UserRepository;
import com.example.mybatis.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImple implements UserService {

    private final UserMapper userMapper;
    private final UserRepository userRepository;

    @Override
    public List<UserResponse> getUser() {
        return userRepository.getUser().stream().map(userMapper::toUserResponse).toList();
    }

    @Override
    public UserResponse createUser(UserRequest user) {
        return userMapper.toUserResponse(userRepository.createUser(user));
    }

    @Override
    public UserResponse updateUser(Long id, UserRequest userRequest) {
        return userMapper.toUserResponse(userRepository.updateUser(id, userRequest));
    }

    @Override
    public UserResponse getUserById(Integer id) {
        return userMapper.toUserResponse(userRepository.getUserById(id));
    }
}
