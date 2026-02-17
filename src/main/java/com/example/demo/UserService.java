package com.example.demo;

import org.springframework.lang.NonNull;

import com.example.demo.dto.UserResponse;
import com.example.demo.dto.CreateUserRequest;


import java.util.List;
public interface UserService {

   @NonNull
   List<UserResponse> findAll();

   @NonNull
   UserResponse findById(@NonNull Integer userId);

   @NonNull
   UserResponse createUser(@NonNull CreateUserRequest request);

   @NonNull
   UserResponse update(@NonNull Integer userId, @NonNull CreateUserRequest request);

   void delete(@NonNull Integer userId);
}