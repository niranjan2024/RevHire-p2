package com.revhire.controller;

import com.revhire.dto.*;
import com.revhire.entity.User;
import com.revhire.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest req) {
        authService.register(req);
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<User> login(@RequestBody LoginRequest req) {
        return ResponseEntity.ok(authService.login(req));
    }

    @PostMapping("/forgot-password")
    public String forgotPassword(@RequestBody ForgotPasswordRequest req) {
        return authService.getSecurityQuestion(req.email);
    }

    @PutMapping("/reset-password")
    public String resetPassword(@RequestBody ResetPasswordRequest req) {
        authService.resetPassword(req.email, req.answer, req.newPassword);
        return "Password reset successful";
    }

    @PutMapping("/change-password")
    public String changePassword(@RequestBody ChangePasswordRequest req) {
        authService.changePassword(req.email, req.oldPassword, req.newPassword);
        return "Password changed successfully";
    }
}
