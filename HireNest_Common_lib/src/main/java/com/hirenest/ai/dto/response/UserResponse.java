package com.hirenest.ai.dto.response;

import com.hirenest.ai.domain.UserRole;
import com.hirenest.ai.domain.UserStatus;
import lombok.Builder;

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
