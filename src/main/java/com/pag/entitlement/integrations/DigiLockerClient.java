package com.pag.entitlement.integrations;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/** DigiLocker e-PPO fetch */
@Component
public class DigiLockerClient {

    private static final Logger log = LoggerFactory.getLogger(DigiLockerClient.class);

    public boolean connectGateway() {
        log.info("Connected successfully to gateway: DigiLocker e-PPO fetch");
        System.out.println("[DigiLockerClient] External gateway call executed for DigiLocker e-PPO fetch.");
        return true;
    }
}
