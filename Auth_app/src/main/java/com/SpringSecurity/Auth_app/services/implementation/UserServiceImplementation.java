package com.SpringSecurity.Auth_app.services.implementation;

import com.SpringSecurity.Auth_app.dtos.UserDto;
import com.SpringSecurity.Auth_app.entities.Role;
import com.SpringSecurity.Auth_app.entities.User;
import com.SpringSecurity.Auth_app.exceptions.EmailAlreadyExistsException;
import com.SpringSecurity.Auth_app.exceptions.ResourceNotFoundException;
import com.SpringSecurity.Auth_app.mapper.UserMapper;
import com.SpringSecurity.Auth_app.repositories.RoleRepository;
import com.SpringSecurity.Auth_app.repositories.UserRepository;
import com.SpringSecurity.Auth_app.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;


@Service
@RequiredArgsConstructor
public class UserServiceImplementation implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final RoleRepository roleRepository;

    private User findUserById(String userId){
    return userRepository.findById(UUID.fromString(userId))
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    @Override
    @Transactional
    public UserDto createUser(UserDto userDto) {
        if(userRepository.existsByEmail(userDto.getEmail())){
            throw new EmailAlreadyExistsException("Email already exists");
        }
        User user=userMapper.dtoToEntity(userDto);
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));

        Role defaultRole=roleRepository
                .findByRoleName("ROLE_USER")
                .orElseThrow(() -> new IllegalArgumentException("Default user Role not found"));
        user.getRoles().add(defaultRole);
        User savedUser=userRepository.save(user);
        return userMapper.entityToDto(savedUser);
    }

    @Override
    @Transactional(readOnly = true)
    public UserDto getUserByEmail(String email) {
        User user=userRepository.findByEmail(email)
                .orElseThrow(()->new ResourceNotFoundException("User not found"));

        return userMapper.entityToDto(user);
    }

    @Override
    @Transactional
    public UserDto updateUser(UserDto userDto, String userId) {
       User existingUser=findUserById(userId);
        existingUser.setName(userDto.getName());
        existingUser.setImage(userDto.getImage());
        existingUser.setGender(userDto.getGender());
        existingUser.setAddress(userDto.getAddress());

        return userMapper.entityToDto(existingUser);
    }

    @Override
    @Transactional
    public void deleteUser(String userId) {
     userRepository.delete(findUserById(userId));
    }

    @Override
    @Transactional(readOnly = true)
    public UserDto getUserById(String userId) {
        return userMapper.entityToDto(findUserById(userId));
    }

    @Override
    @Transactional(readOnly = true)
    public Iterable<UserDto> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(userMapper::entityToDto)
                .toList();
    }
}
