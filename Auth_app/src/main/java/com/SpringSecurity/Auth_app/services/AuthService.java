package com.SpringSecurity.Auth_app.services;

import com.SpringSecurity.Auth_app.dtos.AuthResponse;
import com.SpringSecurity.Auth_app.dtos.LoginRequest;
import com.SpringSecurity.Auth_app.dtos.RefreshTokenRequest;
import com.SpringSecurity.Auth_app.dtos.UserDto;

public interface AuthService {

    UserDto registerUser(UserDto userDto);

    AuthResponse login(LoginRequest loginRequest);

    AuthResponse refreshToken(RefreshTokenRequest request);

    void logout(String refreshToken);
}