package com.re.Smart_E_Shop.controller;

import com.re.Smart_E_Shop.dto.AuthResponse;
import com.re.Smart_E_Shop.dto.LoginRequest;
import com.re.Smart_E_Shop.dto.RegisterRequest;
import com.re.Smart_E_Shop.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller cung cấp các endpoint xác thực công khai (Public Authentication APIs).
 */
@RestController
@RequestMapping("/api/v1/public/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * API Đăng ký tài khoản Khách hàng mới.
     */
    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody RegisterRequest request) {
        String response = authService.register(request);
        return ResponseEntity.ok(response);
    }

    /**
     * API Đăng nhập hệ thống và trả về JWT Token.
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }
}
