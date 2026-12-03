package com.hirenest.ai.service;

import com.hirenest.ai.dto.request.LoginRequest;
import com.hirenest.ai.dto.request.RefreshRequest;
import com.hirenest.ai.dto.request.SignupRequest;
import com.hirenest.ai.dto.response.AuthResponse;

public interface AuthService {

    AuthResponse signup(SignupRequest request);
    AuthResponse login(LoginRequest request);
    AuthResponse refreshToken(RefreshRequest request);

}
