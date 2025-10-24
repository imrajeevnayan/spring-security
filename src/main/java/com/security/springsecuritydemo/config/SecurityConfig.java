package com.security.springsecuritydemo.config;

import org.springframework.boot.web.servlet.filter.OrderedFormContentFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, OrderedFormContentFilter formContentFilter) throws Exception {
        http
                .authorizeHttpRequests(auth->auth
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/home**").hasAnyRole("USER","ADMIN")
                        .anyRequest().permitAll()
                )
                .formLogin(form->form.loginPage("/login")
                        .defaultSuccessUrl("/home",true)
                        .permitAll())
                .logout(logout->logout.permitAll());
        return http.build();

    }
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}

