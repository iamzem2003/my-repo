package com.example.authredis.service;

import com.example.authredis.dto.auth.AuthResponse;
import com.example.authredis.dto.auth.LoginRequest;
import com.example.authredis.dto.auth.RegisterRequest;
import com.example.authredis.model.User;
import com.example.authredis.repository.UserRepository;
import com.example.authredis.exception.BadRequestException;
import com.example.authredis.exception.UnauthorizedException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @CacheEvict(cacheNames = "usersByEmail", key = "#request.email().toLowerCase()")
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        String email = request.email().toLowerCase();
        if (userRepository.existsByEmail(email)) {
            throw new BadRequestException("Email da duoc su dung");
        }

        User user = userRepository.save(new User(
                request.name().trim(),
                email,
                passwordEncoder.encode(request.password())
        ));

        return new AuthResponse("Dang ky thanh cong", user.getId(), user.getName(), user.getEmail());
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        String email = request.email().toLowerCase();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UnauthorizedException("Email hoac mat khau khong dung"));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new UnauthorizedException("Email hoac mat khau khong dung");
        }

        return new AuthResponse("Dang nhap thanh cong", user.getId(), user.getName(), user.getEmail());
    }
}
