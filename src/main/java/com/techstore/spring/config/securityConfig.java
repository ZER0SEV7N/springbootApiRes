package com.techstore.spring.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class securityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Deshabilita protección CSRF (necesario para APIs REST con POST)
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll() // Permite TODAS las peticiones
            ); // Usar autenticación básica HTTP (puedes cambiar esto por JWT u otro método)

        return http.build();
    }
}
