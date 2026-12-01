package com.hirenest.ai.mapper;

import com.hirenest.ai.dto.request.UserResponse;
import com.hirenest.ai.model.User;

import java.time.LocalDateTime;

public class UserMapper {

    public static UserResponse toResponse(User user){
        if (user == null) {
            return null;
        }
        return UserResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .userRole(user.getUserRole())
                .lastLoginAt(LocalDateTime.now())
                .build();
    }
}
