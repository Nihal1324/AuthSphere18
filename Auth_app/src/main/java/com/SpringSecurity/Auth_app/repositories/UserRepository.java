package com.SpringSecurity.Auth_app.repositories;

import com.SpringSecurity.Auth_app.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

}
