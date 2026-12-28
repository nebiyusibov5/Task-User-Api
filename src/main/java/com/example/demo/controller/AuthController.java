package com.example.demo.controller;


import com.example.demo.dto.request.LoginRequestDto;
import com.example.demo.entity.UserEntity;
import com.example.demo.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/login")
    public String login(@RequestBody @Valid LoginRequestDto requestDto) {
        return service.login(requestDto);
    }

    @GetMapping("/me")
    public Map<String, Object> me(@AuthenticationPrincipal UserEntity user) {
        return Map.of(
                "id", user.getId(),
                "username", user.getUsername(),
                "roles", user.getAuthorities().stream()
                        .map(GrantedAuthority::getAuthority).toList());
    }
}
