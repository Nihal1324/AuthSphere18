package com.SpringSecurity.Auth_app.services;

import com.SpringSecurity.Auth_app.dtos.UserDto;

public interface UserService {
    //Create user
    UserDto createUser(UserDto userDto);

    //get user by email
    UserDto getUserByEmail(String email);

    //Update user
    UserDto updateUser(UserDto userDto,String userId);

    //delete user
    void deleteUser(String userId);

    //get user by id
    UserDto getUserById(String userId);

    //get all user
    Iterable<UserDto> getAllUsers();
}
