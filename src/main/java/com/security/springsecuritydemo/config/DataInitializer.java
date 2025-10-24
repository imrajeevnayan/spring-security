package com.security.springsecuritydemo.config;

import com.security.springsecuritydemo.model.User;
import com.security.springsecuritydemo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner init(UserRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.findFirstByUsername("admin").isEmpty()) {
                repo.save(User.builder()
                        .username("admin")
                        .password(encoder.encode("admin123"))
                        .role("ROLE_ADMIN")
                        .build());
            }
            if (repo.findFirstByUsername("user").isEmpty()) {
                repo.save(User.builder()
                        .username("user")
                        .password(encoder.encode("user123"))
                        .role("ROLE_USER")
                        .build());
            }
        };
    }
}
