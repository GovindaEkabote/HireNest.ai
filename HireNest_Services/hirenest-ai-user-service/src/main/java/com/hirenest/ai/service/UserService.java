package com.hirenest.ai.service;

import com.hirenest.ai.dto.request.UpdateUserRequest;
import com.hirenest.ai.dto.response.UserResponse;
import com.hirenest.ai.model.User;

import java.util.List;

public interface UserService {

    User getUserByEmail(String email);
    User getUserById(Long id);
    List<User> getAllUsers();
    UserResponse updateProfile(String email, UpdateUserRequest request);
    UserResponse suspendUser(Long id) throws Exception;
    UserResponse activateUser(Long id) throws Exception;
    UserResponse deleteUser(Long id) throws Exception;

};
