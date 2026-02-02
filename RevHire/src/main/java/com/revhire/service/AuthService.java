package com.revhire.service;

import org.springframework.stereotype.Service;

import com.revhire.dto.LoginRequest;
import com.revhire.dto.RegisterRequest;
import com.revhire.entity.User;
import com.revhire.exception.BusinessException;
import com.revhire.repository.UserRepository;
import com.revhire.util.InputValidator;
import com.revhire.util.PasswordUtil;

@Service
public class AuthService {

    private final UserRepository userRepo;

    public AuthService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public void register(RegisterRequest req) {

        if (!InputValidator.isValidEmail(req.email))
            throw new BusinessException("Invalid email");

        if (!InputValidator.isStrongPassword(req.password))
            throw new BusinessException("Weak password");

        User user = new User();
        user.setUsername(req.username);
        user.setEmail(req.email);
        user.setPassword(PasswordUtil.hashPassword(req.password));
        user.setRole(req.role);
        user.setSecurityQuestion(req.question);
        user.setSecurityAnswer(req.answer);

        userRepo.save(user);
    }

    public User login(LoginRequest req) {

        return userRepo
                .findByEmailAndPassword(
                        req.email,
                        PasswordUtil.hashPassword(req.password))
                .orElseThrow(() ->
                        new BusinessException("Invalid credentials"));
    }

    public String getSecurityQuestion(String email) {

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new BusinessException("User not found"));

        return user.getSecurityQuestion();
    }

    public void resetPassword(String email, String answer, String newPassword) {

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new BusinessException("User not found"));

        if (!user.getSecurityAnswer().equals(answer))
            throw new BusinessException("Wrong security answer");

        user.setPassword(PasswordUtil.hashPassword(newPassword));
        userRepo.save(user);
    }

    public void changePassword(String email, String oldPassword, String newPassword) {

        User user = userRepo.findByEmailAndPassword(
                email,
                PasswordUtil.hashPassword(oldPassword)
        ).orElseThrow(() -> new BusinessException("Invalid old password"));

        user.setPassword(PasswordUtil.hashPassword(newPassword));
        userRepo.save(user);
    }

}
