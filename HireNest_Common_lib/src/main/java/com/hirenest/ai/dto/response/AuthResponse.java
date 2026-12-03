package com.hirenest.ai.dto.response;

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
