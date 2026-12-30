package com.SpringSecurity.Auth_app.mapper;

import com.SpringSecurity.Auth_app.dtos.UserDto;
import com.SpringSecurity.Auth_app.entities.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserDto entityToDto(User user){
        return UserDto.builder()
                .email(user.getEmail())
                .name(user.getName())
                .image(user.getImage())
                .build();
    }
    public User dtoToEntity(UserDto userDto){
        return User.builder()
                .email(userDto.getEmail())
                .name(userDto.getName())
                .image(userDto.getImage())
                .build();
    }
}
