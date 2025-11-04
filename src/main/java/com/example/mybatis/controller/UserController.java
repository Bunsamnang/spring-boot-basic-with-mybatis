package com.example.mybatis.controller;


import com.example.mybatis.dto.request.UserRequest;
import com.example.mybatis.dto.response.ApiResponse;
import com.example.mybatis.dto.response.UserResponse;
import com.example.mybatis.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;



    @GetMapping("/")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getUser(){

        List<UserResponse> users = userService.getUser();
        if (users == null) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).
                    body(new ApiResponse<>("error", "Failed to fetch users", null));
        }
        return ResponseEntity.ok(new ApiResponse<>("success", "Users fetched successfully", users));
    }


    @GetMapping("/{user-id}")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(@PathVariable("user-id") Integer id){
        UserResponse user = userService.getUserById(id);

        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).
                    body(new ApiResponse<>("error", "User not found", null));
        }

        return ResponseEntity.ok(new ApiResponse<>("success", "User fetched successfully", user));
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<UserResponse>> addUser(@RequestBody UserRequest user) {
        UserResponse addedUser = userService.createUser(user);
        if (addedUser == null) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).
                    body(new ApiResponse<>("error", "Failed to add user", null));
        }
        return ResponseEntity.ok(new ApiResponse<>("success", "User added successfully", addedUser));
    }

    @PutMapping("/edit/{user-id}")
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(@PathVariable("user-id") Long id, @RequestBody UserRequest userRequest){
        UserResponse editedUser = userService.updateUser(id, userRequest);

        if (editedUser == null) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).
                    body(new ApiResponse<>("error", "Failed to update user", null));
        }
        return ResponseEntity.ok(new ApiResponse<>("success", "User updated successfully", editedUser));
    }
}
