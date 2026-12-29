package com.SpringSecurity.Auth_app.dtos;

import com.SpringSecurity.Auth_app.entities.Address;
import com.SpringSecurity.Auth_app.entities.Auth_Provider;
import com.SpringSecurity.Auth_app.entities.Role;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDto {


    private UUID id;
    private String email;
    private String name;
    private String password;
    private String image;
    private boolean enable=true;
    private Instant createdAt;
    private Instant updatedAt;
    private Auth_Provider provider=Auth_Provider.LOCAL;
    private Set<RoleDto> roles=new HashSet<>();
    private String gender;
    private Address address;
}
