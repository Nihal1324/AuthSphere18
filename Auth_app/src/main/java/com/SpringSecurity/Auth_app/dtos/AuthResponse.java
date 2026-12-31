package com.SpringSecurity.Auth_app.dtos;

public record AuthResponse(

        String accessToken,
        String refreshToken,
        String tokenType,
        long expiresIn,
        UserDto user

) {
}