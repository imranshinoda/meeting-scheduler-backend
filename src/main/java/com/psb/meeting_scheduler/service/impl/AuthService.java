package com.psb.meeting_scheduler.service.impl;

import com.psb.meeting_scheduler.auth.AuthProviderFactory;
import com.psb.meeting_scheduler.auth.UserInfo;
import com.psb.meeting_scheduler.dto.LoginRequest;
import com.psb.meeting_scheduler.dto.LoginResponse;
import com.psb.meeting_scheduler.security.JwtUtil;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthProviderFactory
            authProviderFactory;
    private final JwtUtil jwtUtil;

    public LoginResponse login(
            LoginRequest request) {

        UserInfo user =
                authProviderFactory
                        .getProvider()
                        .authenticate(
                                request.getUsername(),
                                request.getPassword());
        String role =
                user.isAdmin()
                        ? "ADMIN"
                        : "USER";

        String token =
                jwtUtil.generateToken(
                        user.getUsername(),
                        role);
        
        return LoginResponse.builder()
                .username(user.getUsername())
                .displayName(
                        user.getDisplayName())
                .email(
                        user.getEmail())
                .role(role)
                .token(token)
                .build();
    }
}
