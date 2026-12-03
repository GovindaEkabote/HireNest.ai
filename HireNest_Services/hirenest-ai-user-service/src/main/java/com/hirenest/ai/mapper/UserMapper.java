package com.hirenest.ai.mapper;

import com.hirenest.ai.dto.request.UpdateUserRequest;
import com.hirenest.ai.dto.response.UserResponse;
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
                .userStatus(user.getUserStatus())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .lastLoginAt(LocalDateTime.now())
                .build();
    }

    public static User toUpdate(User user, UpdateUserRequest request){

        if (request == null){
            return null;
        }
        if (request.getFullName() != null){
            user.setFullName(request.getFullName());
        }
        if (request.getProfilePictureUrl() != null){
            user.setProfilePictureUrl(request.getProfilePictureUrl());
        }
        if (request.getPhoneNumber() != null){
            user.setPhoneNumber(request.getPhoneNumber());
        }
        return user;
    }
}
