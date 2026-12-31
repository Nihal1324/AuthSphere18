package com.SpringSecurity.Auth_app.dtos;

import com.SpringSecurity.Auth_app.entities.Address;
import com.SpringSecurity.Auth_app.entities.Auth_Provider;
import com.SpringSecurity.Auth_app.entities.Role;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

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

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 50,
            message = "Name must contain 2 to 50 characters")
    private String name;

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 64,
            message = "Password must contain 8 to 64 characters")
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
