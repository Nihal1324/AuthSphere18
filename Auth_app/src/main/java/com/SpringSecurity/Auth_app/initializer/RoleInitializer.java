package com.SpringSecurity.Auth_app.initializer;

import com.SpringSecurity.Auth_app.entities.Role;
import com.SpringSecurity.Auth_app.repositories.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RoleInitializer implements CommandLineRunner {
private final RoleRepository roleRepository;
@Override
    public void run(String... args){
    System.out.println("Role Initializer Started");

    createRoleIfNotExists("ROLE_USER");
    createRoleIfNotExists("ROLE_ADMIN");

    System.out.println("Role Initializer Completed");
}
private void createRoleIfNotExists(String roleName){
    if(!    roleRepository.existsByRoleName(roleName)) {
        Role role = Role.builder()
                .roleName(roleName)
                .build();
        roleRepository.save(role);
        System.out.println("Role created: " + roleName);
    }
    else{

        System.out.println("Role already exists: " + roleName);
    }
}

}
