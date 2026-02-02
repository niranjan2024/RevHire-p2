package com.revhire.service;

import com.revhire.dto.LoginRequest;
import com.revhire.dto.RegisterRequest;
import com.revhire.entity.User;
import com.revhire.exception.BusinessException;
import com.revhire.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private AuthService authService;

    @Test
    void register_success() {
        RegisterRequest req = new RegisterRequest();
        req.username = "test";
        req.email = "test@gmail.com";
        req.password = "Test@123";
        req.role = "JOB_SEEKER";
        req.question = "pet";
        req.answer = "dog";

        authService.register(req);

        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void login_success() {
        LoginRequest req = new LoginRequest();
        req.email = "test@gmail.com";
        req.password = "Test@123";

        User user = new User();
        user.setEmail(req.email);

        when(userRepository.findByEmailAndPassword(any(), any()))
                .thenReturn(Optional.of(user));

        User result = authService.login(req);

        assertNotNull(result);
        assertEquals(req.email, result.getEmail());
    }

    @Test
    void login_invalidCredentials() {
        LoginRequest req = new LoginRequest();
        req.email = "wrong@gmail.com";
        req.password = "wrong";

        when(userRepository.findByEmailAndPassword(any(), any()))
                .thenReturn(Optional.empty());

        assertThrows(BusinessException.class, () -> authService.login(req));
    }
}
