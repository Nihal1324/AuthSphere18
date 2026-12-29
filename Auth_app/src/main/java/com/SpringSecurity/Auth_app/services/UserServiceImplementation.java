package com.SpringSecurity.Auth_app.services;

import com.SpringSecurity.Auth_app.dtos.UserDto;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImplementation implements UserService{

    @Override
    public UserDto createUser(UserDto userDto) {
        return null;
    }

    @Override
    public UserDto getUserByEmail(String email) {
        return null;
    }

    @Override
    public UserDto updateUser(UserDto userDto, String userId) {
        return null;
    }

    @Override
    public void deleteUser(String userId) {

    }

    @Override
    public UserDto getUserById(String userId) {
        return null;
    }

    @Override
    public Iterable<UserDto> getAllUsers() {
        return null;
    }
}
