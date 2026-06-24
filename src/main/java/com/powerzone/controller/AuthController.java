package com.powerzone.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.powerzone.dto.request.LoginRequest;
import com.powerzone.dto.response.LoginResponse;
import com.powerzone.security.JwtUtil;
import com.powerzone.security.SecurityUser;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthController(AuthenticationManager authenticationManager,
            JwtUtil jwtUtil) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(), request.getPassword()));

        SecurityUser securityUser = (SecurityUser) authentication
                .getPrincipal();

        String token = jwtUtil.generateToken(
                securityUser.getUsername(),
                securityUser.getAuthorities().stream()
                        .findFirst()
                        .map(g -> g.getAuthority()
                                .replace("ROLE_", ""))
                        .orElse("USUARIO"));

        String role = securityUser.getAuthorities().stream()
                .findFirst()
                .map(g -> g.getAuthority().replace("ROLE_", ""))
                .orElse("USUARIO");

        LoginResponse response = new LoginResponse(
                token,
                securityUser.getId(),
                securityUser.getFullName(),
                securityUser.getUsername(),
                role);

        return ResponseEntity.ok(response);
    }
}
