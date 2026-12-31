package com.pag.entitlement.controllers;

import com.pag.entitlement.models.entities.AppUser;
import com.pag.entitlement.repositories.AppUserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AppUserRepository userRepository;

    public AuthController(AppUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/me")
    public Map<String, String> me(Authentication auth) {
        String role = auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst()
                .orElse("ROLE_NONE");
        String dept = userRepository.findByUsername(auth.getName())
                .map(AppUser::getDepartment)
                .orElse("ALL");
        return Map.of(
                "username", auth.getName(),
                "role", role,
                "department", dept != null ? dept : "ALL"
        );
    }
}
