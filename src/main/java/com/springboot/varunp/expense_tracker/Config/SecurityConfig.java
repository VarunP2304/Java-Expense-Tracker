package com.springboot.varunp.expense_tracker.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        // 1. Authorize all requests to be permitted
        http.authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll());

        // 2. Disable Spring's CSRF protection, because Vaadin has its own.
        //    This is a common point of conflict.
        http.csrf(csrf -> csrf.disable());

        return http.build();
    }
}