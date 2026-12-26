package com.psb.meeting_scheduler.controller;

import com.psb.meeting_scheduler.dto.LoginRequest;
import com.psb.meeting_scheduler.dto.LoginResponse;
import com.psb.meeting_scheduler.service.impl.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody
            LoginRequest request) {

        return authService.login(
                request);
    }
}
