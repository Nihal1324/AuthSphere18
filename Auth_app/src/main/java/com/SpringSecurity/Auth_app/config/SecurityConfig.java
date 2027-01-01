package com.SpringSecurity.Auth_app.config;

import jakarta.servlet.DispatcherType;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(auth -> auth

                        .dispatcherTypeMatchers(DispatcherType.ERROR)
                        .permitAll()

                        .requestMatchers(HttpMethod.GET, "/csrf")
                        .permitAll()

                        .requestMatchers(HttpMethod.POST,
                                "/api/v1/auth/register")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET,
                                "/api/v1/auth/me")
                        .authenticated()

                        .requestMatchers(
                                "/api/v1/users",
                                "/api/v1/users/**")
                        .hasRole("ADMIN")

                        .anyRequest()
                        .authenticated()
                )

                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}