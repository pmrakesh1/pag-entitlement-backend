package com.pag.entitlement.controllers;

import com.pag.entitlement.models.entities.AppUser;
import com.pag.entitlement.repositories.AppUserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class AdminUserController {

    private final AppUserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public AdminUserController(AppUserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    private boolean isFullAdmin(AppUser user) {
        return user != null && "ADMIN".equalsIgnoreCase(user.getRole());
    }

    @GetMapping
    public ResponseEntity<List<AppUser>> getAllUsers(Authentication auth) {
        AppUser current = repository.findByUsername(auth.getName()).orElse(null);
        List<AppUser> users;

        if (isFullAdmin(current)) {
            // ADMIN को सभी विभाग के सभी यूज़र दिखेंगे
            users = repository.findAll();
        } else if (current != null && "DEPT_ADMIN".equalsIgnoreCase(current.getRole())
                && current.getDepartment() != null) {
            // DEPT_ADMIN को सिर्फ़ अपने विभाग के यूज़र दिखेंगे (ADMIN को छोड़कर)
            users = repository.findAll().stream()
                    .filter(u -> current.getDepartment().equalsIgnoreCase(u.getDepartment()))
                    .filter(u -> !"ADMIN".equalsIgnoreCase(u.getRole()))
                    .toList();
        } else {
            users = List.of();
        }

        users.forEach(u -> u.setPassword(""));
        return ResponseEntity.ok(users);
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody AppUser user, Authentication auth) {
        AppUser current = repository.findByUsername(auth.getName()).orElse(null);

        if (user.getUsername() == null || user.getUsername().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Username खाली नहीं हो सकता"));
        }
        if (user.getPassword() == null || user.getPassword().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Password खाली नहीं हो सकता"));
        }

        String cleanUsername = user.getUsername().trim();
        if (repository.findByUsername(cleanUsername).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", "यह Username पहले से मौजूद है!"));
        }

        String targetRole = user.getRole() != null ? user.getRole().trim().toUpperCase() : "ENTRY";
        String targetDept = user.getDepartment() != null && !user.getDepartment().isBlank()
                ? user.getDepartment().trim().toUpperCase() : "ALL";

        // DEPT_ADMIN सिर्फ़ अपने विभाग में ENTRY या VIEWER यूज़र बना सकता है
        if (!isFullAdmin(current)) {
            if ("ADMIN".equals(targetRole) || "DEPT_ADMIN".equals(targetRole)) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body(Map.of("error", "DEPT_ADMIN केवल ENTRY या VIEWER यूज़र बना सकता है।"));
            }
            targetDept = current.getDepartment().trim().toUpperCase();
        }

        user.setUsername(cleanUsername);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(targetRole);
        user.setDepartment(targetDept);
        user.setActive(true);

        AppUser saved = repository.save(user);
        saved.setPassword("");
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody AppUser updated, Authentication auth) {
        AppUser current = repository.findByUsername(auth.getName()).orElse(null);
        AppUser existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        if (!isFullAdmin(current)) {
            if ("ADMIN".equalsIgnoreCase(existing.getRole())
                    || !existing.getDepartment().equalsIgnoreCase(current.getDepartment())) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body(Map.of("error", "आप केवल अपने विभाग के यूज़र को एडिट कर सकते हैं।"));
            }
        }

        existing.setFullName(updated.getFullName());

        if (updated.getRole() != null && !updated.getRole().isBlank()) {
            String newRole = updated.getRole().trim().toUpperCase();
            if (!isFullAdmin(current) && ("ADMIN".equals(newRole) || "DEPT_ADMIN".equals(newRole))) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body(Map.of("error", "DEPT_ADMIN केवल ENTRY या VIEWER रोल सेट कर सकता है।"));
            }
            existing.setRole(newRole);
        }

        if (isFullAdmin(current) && updated.getDepartment() != null && !updated.getDepartment().isBlank()) {
            existing.setDepartment(updated.getDepartment().trim().toUpperCase());
        }

        if (updated.getPassword() != null && !updated.getPassword().isBlank()) {
            existing.setPassword(passwordEncoder.encode(updated.getPassword()));
        }

        AppUser saved = repository.save(existing);
        saved.setPassword("");
        return ResponseEntity.ok(saved);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<?> toggleStatus(@PathVariable Long id, @RequestParam boolean active, Authentication auth) {
        AppUser current = repository.findByUsername(auth.getName()).orElse(null);
        AppUser existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        if (!isFullAdmin(current)) {
            if ("ADMIN".equalsIgnoreCase(existing.getRole())
                    || !existing.getDepartment().equalsIgnoreCase(current.getDepartment())) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body(Map.of("error", "आप केवल अपने विभाग के यूज़र का स्टेटस बदल सकते हैं।"));
            }
        }

        existing.setActive(active);
        AppUser saved = repository.save(existing);
        saved.setPassword("");
        return ResponseEntity.ok(saved);
    }
}
