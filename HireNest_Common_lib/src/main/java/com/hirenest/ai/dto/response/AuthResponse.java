package com.hirenest.ai.dto.response;

import com.hirenest.ai.dto.request.UserResponse;
import lombok.Data;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponse {

    private String title;
    private String jwtToken;
    private String refreshToken;
    private  String message;
    private UserResponse response;

}
