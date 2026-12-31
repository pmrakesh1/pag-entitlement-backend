package com.pag.entitlement.config;

import jakarta.servlet.DispatcherType;
import org.springframework.boot.actuate.autoconfigure.security.servlet.EndpointRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .httpBasic(basic -> basic.authenticationEntryPoint((request, response, authException) -> {
                response.setStatus(401);
                response.setContentType("application/json");
                response.getWriter().write("{\"error\":\"Invalid username or password\"}");
            }))
            .authorizeHttpRequests(auth -> auth
                .dispatcherTypeMatchers(DispatcherType.FORWARD, DispatcherType.ERROR).permitAll()
                .requestMatchers(EndpointRequest.to("health", "info")).permitAll()
                .requestMatchers(
                    "/",
                    "/index.html",
                    "/favicon.ico",
                    "/v3/api-docs/**",
                    "/swagger-ui/**",
                    "/swagger-ui.html"
                ).permitAll()

                .requestMatchers("/api/auth/me").authenticated()

                // यूज़र मैनेजमेंट: ADMIN (सब कुछ) और DEPT_ADMIN (सिर्फ़ अपना विभाग)
                .requestMatchers("/api/users/**").hasAnyRole("ADMIN", "DEPT_ADMIN")

                // 1. नया रिकॉर्ड जोड़ना (POST): ENTRY, DEPT_ADMIN, ADMIN
                .requestMatchers(HttpMethod.POST, "/api/**").hasAnyRole("ENTRY", "DEPT_ADMIN", "ADMIN")

                // 2. सारा डेटा देखना (GET): VIEWER, DEPT_ADMIN, ADMIN
                .requestMatchers(HttpMethod.GET, "/api/**").hasAnyRole("VIEWER", "DEPT_ADMIN", "ADMIN")

                // 3. Edit, Status Update, Delete: DEPT_ADMIN और ADMIN
                .requestMatchers(HttpMethod.PUT, "/api/**").hasAnyRole("DEPT_ADMIN", "ADMIN")
                .requestMatchers(HttpMethod.PATCH, "/api/**").hasAnyRole("DEPT_ADMIN", "ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/**").hasAnyRole("DEPT_ADMIN", "ADMIN")

                .anyRequest().authenticated()
            );

        return http.build();
    }
}
