package com.SpringSecurity.Auth_app.mapper;

import com.SpringSecurity.Auth_app.dtos.RoleDto;
import com.SpringSecurity.Auth_app.dtos.UserDto;
import com.SpringSecurity.Auth_app.entities.User;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class UserMapper {
    public UserDto entityToDto(User user){
        return UserDto.builder()
                .id(user.getId())
                .email(user.getEmail())
                .name(user.getName())
                .image(user.getImage())
                .gender(user.getGender())
                .address(user.getAddress())
                .enable(user.isEnable())
                .provider(user.getProvider())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .roles(user.getRoles()
                        .stream()
                        .map(role -> new RoleDto(
                                role.getId(),
                                role.getRoleName()))
                        .collect(Collectors.toSet()))
                .build();
    }
    public User dtoToEntity(UserDto userDto){
        return User.builder()
                .email(userDto.getEmail())
                .name(userDto.getName())
                .image(userDto.getImage())
                .gender(userDto.getGender())
                .address(userDto.getAddress())
                .build();
    }
}
