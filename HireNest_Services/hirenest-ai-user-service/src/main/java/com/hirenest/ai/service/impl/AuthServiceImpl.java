package com.hirenest.ai.service.impl;

import com.hirenest.ai.domain.UserRole;
import com.hirenest.ai.dto.request.LoginRequest;
import com.hirenest.ai.dto.request.SignupRequest;
import com.hirenest.ai.dto.response.AuthResponse;
import com.hirenest.ai.exception.ExistException;
import com.hirenest.ai.mapper.UserMapper;
import com.hirenest.ai.model.User;
import com.hirenest.ai.repository.UserRepository;
import com.hirenest.ai.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    @Override
    public AuthResponse signup(SignupRequest request) {
        // check User presence in DB
        if (userRepository.existsByEmail(request.getEmail())){
            throw new ExistException("User already exists");
        }

        if (request.getUserRole() == UserRole.ROLE_ADMIN){
            throw new ExistException("Admin can not register itself");
        }

        // create new user
        // save user to DB
        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(request.getPassword())
                .phoneNumber(request.getPhoneNumber())
                .userRole(request.getUserRole())
                .build();

        User savedUser = userRepository.save(user);
        AuthResponse  response = new AuthResponse();
        response.setTitle("welcome to HireNest"+ savedUser.getFullName());
        response.setMessage("User registered successfully");
        response.setJwtToken("dummy-jwt-token");
        response.setRefreshToken("dummy-refresh-token");
        response.setResponse(UserMapper.toResponse(savedUser));
        return response;
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        return null;
    }
}
