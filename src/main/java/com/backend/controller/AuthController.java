package com.backend.controller;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.web.bind.annotation.*;

import com.backend.dto.ApiResponse;
import com.backend.dto.LoginRequest;
import com.backend.dto.RegisterRequest;
import com.backend.service.UserService;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    
    private final AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public ApiResponse register(@Valid @RequestBody RegisterRequest request) throws Exception {
        userService.registration(request);
        return new ApiResponse("User registered successfully");
    }

    @PostMapping("/login")
    public ApiResponse login(@Valid @RequestBody LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.email(),
                        request.password()
                )
        );

        return new ApiResponse("Login successful");
    }
}
