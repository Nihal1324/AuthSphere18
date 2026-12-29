package com.SpringSecurity.Auth_app.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Table(name = "user_Address")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class Address {
    private String city;
    private String state;
    private String country;
    private String pinCode;
    @Enumerated(EnumType.STRING)
    private AddressType addressType;
}
