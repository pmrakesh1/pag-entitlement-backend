package com.pag.entitlement.config;

import com.pag.entitlement.models.entities.AppUser;
import com.pag.entitlement.repositories.AppUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedUsers(AppUserRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.count() == 0) {
                create(repo, encoder, "entry", "entry123", "Data Entry Operator", "ENTRY");
                create(repo, encoder, "viewer", "viewer123", "Auditor Viewer", "VIEWER");
                create(repo, encoder, "admin", "admin123", "System Admin", "ADMIN");
            }
        };
    }

    private void create(AppUserRepository repo, PasswordEncoder encoder,
                        String username, String rawPass, String fullName, String role) {
        AppUser u = new AppUser();
        u.setUsername(username);
        u.setPassword(encoder.encode(rawPass));
        u.setFullName(fullName);
        u.setRole(role);
        u.setActive(true);
        repo.save(u);
    }
}
