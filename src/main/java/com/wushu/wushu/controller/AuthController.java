package com.wushu.wushu.controller;

import com.wushu.wushu.dto.JwtResponse;
import com.wushu.wushu.dto.LoginRequest;
import com.wushu.wushu.dto.RefreshRequest;
import com.wushu.wushu.dto.common.RegisterRequest;
import com.wushu.wushu.dto.common.VerifyRequest;
import com.wushu.wushu.service.common.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public JwtResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @PostMapping("/refresh")
    public JwtResponse refresh(@RequestBody RefreshRequest request) {
        return authService.refresh(request);
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestBody RefreshRequest request) {
        authService.logout(request);
        return ResponseEntity.ok("Logged out successfully");
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        authService.register(request);
        return ResponseEntity.ok("User registered successfully. Please verify your email.");
    }

    @PostMapping("/verify")
    public ResponseEntity<?> verify(@RequestBody VerifyRequest request) {
        authService.verify(request);
        return ResponseEntity.ok("Email verified successfully. You can now log in.");
    }

    // Если нужно повторно отправить код
    @GetMapping("/resend-verification")
    public ResponseEntity<?> resendVerification(@RequestParam(name = "email") String email) {
        authService.resendVerification(email);
        return ResponseEntity.ok("Verification code resent.");
    }
}