package com.hirenest.ai.service.impl;

import com.hirenest.ai.domain.UserStatus;
import com.hirenest.ai.dto.request.UpdateUserRequest;
import com.hirenest.ai.dto.response.UserResponse;
import com.hirenest.ai.exception.NotFound;
import com.hirenest.ai.mapper.UserMapper;
import com.hirenest.ai.model.User;
import com.hirenest.ai.repository.UserRepository;
import com.hirenest.ai.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User getUserByEmail(String email) {
        User user= userRepository.findByEmail(email);
        if (user == null){
            throw new NotFound("User Not Found");
        }
        return user;
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(
                () -> new NotFound("User Not Found")
        );
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public UserResponse updateProfile(String email, UpdateUserRequest request) {
        User user = getUserByEmail(email);
        UserMapper.toUpdate(user, request);
        User user1 = userRepository.save(user);
        return UserMapper.toResponse(user1);
    }

    @Override
    public UserResponse suspendUser(Long id) throws Exception {
        User user = getUserById(id);
        if (user.getUserStatus()==UserStatus.SUSPENDED){
            throw new Exception("User Already Suspended");
        }
        user.setUserStatus(UserStatus.SUSPENDED);
        user.setSuspendedAt(LocalDateTime.now());
        return UserMapper.toResponse(userRepository.save(user));
    }

    @Override
    public UserResponse activateUser(Long id) throws Exception {
        User user = getUserById(id);
        if (user.getUserStatus()==UserStatus.ACTIVE){
            throw new Exception("User Already Activated");
        }
        user.setUserStatus(UserStatus.ACTIVE );
        user.setSuspendedAt(null);
        return UserMapper.toResponse(userRepository.save(user));
    }

    @Override
    public UserResponse deleteUser(Long id) throws Exception {
        User user = getUserById(id);
        if (user.getUserStatus()==UserStatus.DELETED){
            throw new Exception("User Already deleted");
        }
        user.setUserStatus(UserStatus.DELETED );
        return UserMapper.toResponse(userRepository.save(user));
    }
}
