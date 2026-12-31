package com.pag.entitlement.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthService.class);

    public void initialize() {
        log.info("Initializing AuthService");
        System.out.println("[AuthService] Service active and listening.");
    }
}
