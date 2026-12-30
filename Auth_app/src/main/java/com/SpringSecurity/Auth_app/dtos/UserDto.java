package com.SpringSecurity.Auth_app.dtos;

import com.SpringSecurity.Auth_app.entities.Address;
import com.SpringSecurity.Auth_app.entities.Auth_Provider;
import com.SpringSecurity.Auth_app.entities.Role;
import com.fasterxml.jackson.annotation.JsonProperty;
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
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;
    private String image;
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Boolean enable;
    private Instant createdAt;
    private Instant updatedAt;
    private Auth_Provider provider=Auth_Provider.LOCAL;
    private Set<RoleDto> roles=new HashSet<>();
    private String gender;
    private Address address;
}
