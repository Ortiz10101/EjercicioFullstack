package com.pos.auth.service;

import com.pos.auth.dto.LoginRequest;
import com.pos.auth.entity.AppUser;
import com.pos.auth.repository.AppUserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private AppUserRepository repository;

    @Test
    void loginReturnsJwt() {
        var passwordEncoder = new BCryptPasswordEncoder();
        var user = new AppUser();
        user.setUsername("admin");
        user.setPassword(passwordEncoder.encode("admin123"));
        user.setRole("ADMIN");

        when(repository.findByUsername("admin")).thenReturn(Optional.of(user));

        var service = new AuthService(repository, passwordEncoder, "ClaveSecretaExamenFullStackLuisJavierOrtizAlonso2026", 120);
        var response = service.login(new LoginRequest("admin", "admin123"));

        assertThat(response.token()).isNotBlank();
        assertThat(response.tokenType()).isEqualTo("Bearer");
        assertThat(response.role()).isEqualTo("ADMIN");
    }
}
