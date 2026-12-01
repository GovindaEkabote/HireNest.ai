package com.hirenest.ai.dto.request;

import com.hirenest.ai.domain.UserRole;
import com.hirenest.ai.domain.UserStatus;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {


    private Long id;
    private String fullName;
    private String email;
    private String password;
    private String phoneNumber;
    private String profilePictureUrl;
    private UserRole userRole;
    private UserStatus userStatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime lastLoginAt;
}
