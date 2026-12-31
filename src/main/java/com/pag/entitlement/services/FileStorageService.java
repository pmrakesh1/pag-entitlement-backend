package com.pag.entitlement.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class FileStorageService {

    private static final Logger log = LoggerFactory.getLogger(FileStorageService.class);

    public void initialize() {
        log.info("Initializing FileStorageService");
        System.out.println("[FileStorageService] Service active and listening.");
    }
}
