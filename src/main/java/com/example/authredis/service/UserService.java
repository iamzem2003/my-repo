package com.example.authredis.service;

import com.example.authredis.dto.user.UserResponse;
import com.example.authredis.repository.UserRepository;
import com.example.authredis.exception.NotFoundException;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Cacheable(cacheNames = "usersByEmail", key = "#email.toLowerCase()")
    @Transactional(readOnly = true)
    public UserResponse findByEmail(String email) {
        return userRepository.findByEmail(email.toLowerCase())
                .map(UserResponse::from)
                .orElseThrow(() -> new NotFoundException("Khong tim thay user"));
    }
}
