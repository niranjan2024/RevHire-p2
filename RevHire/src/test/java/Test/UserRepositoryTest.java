package com.revhire.repository;

import com.revhire.entity.User;
import com.revhire.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testSaveUser() {
        User user = new User();
        user.setUsername("niranjan");
        user.setEmail("niranjan@test.com");
        user.setPassword("hashed123");
        user.setRole("JOB_SEEKER");

        User savedUser = userRepository.save(user);

        assertThat(savedUser.getUserId()).isNotNull();
    }
}
