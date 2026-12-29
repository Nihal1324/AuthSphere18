package com.SpringSecurity.Auth_app.entities;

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
@Entity
@Table(name="users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "user_id")
    private UUID id;
    @Column(name = "user_email_id",unique = true,nullable = false)
    private String email;
    @Column(name = "user_name")
    private String name;
    private String password;
    private String image;
    @Builder.Default
    private boolean enable=true;
    @Column(updatable = false)
    private Instant createdAt;

    private Instant updatedAt;
    @Builder.Default
    @Enumerated(EnumType.STRING)
    private Auth_Provider provider=Auth_Provider.LOCAL;
    @Builder.Default
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "user_roles",
    joinColumns = @JoinColumn(name = "user_id"),
    inverseJoinColumns = @JoinColumn(name = "role_id"))
    private Set<Role> roles=new HashSet<>();
    private String gender;
    @Embedded
    private Address address;
    @PrePersist
    protected void onCreate(){
        Instant now=Instant.now();
        if(createdAt == null){
            createdAt = now;
        }
        updatedAt = now;
    }
    @PreUpdate
    protected void onUpdate(){
    updatedAt = Instant.now();
    }


}
