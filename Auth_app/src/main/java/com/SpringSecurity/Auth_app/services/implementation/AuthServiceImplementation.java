package com.SpringSecurity.Auth_app.services.Implementation;

import com.SpringSecurity.Auth_app.dtos.AuthResponse;
import com.SpringSecurity.Auth_app.dtos.LoginRequest;
import com.SpringSecurity.Auth_app.dtos.RefreshTokenRequest;
import com.SpringSecurity.Auth_app.dtos.UserDto;
import com.SpringSecurity.Auth_app.services.AuthService;
import com.SpringSecurity.Auth_app.services.UserService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImplementation implements AuthService {

    private final UserService userService;

    @Override
    public UserDto registerUser(UserDto userDto) {
        return userService.createUser(userDto);
    }

    @Override
    public AuthResponse login(LoginRequest loginRequest) {
        throw new UnsupportedOperationException(
                "Login is not implemented yet"
        );
    }

    @Override
    public AuthResponse refreshToken(RefreshTokenRequest request) {
        throw new UnsupportedOperationException(
                "Token refresh is not implemented yet"
        );
    }

    @Override
    public void logout(String refreshToken) {
        throw new UnsupportedOperationException(
                "Logout is not implemented yet"
        );
    }
}