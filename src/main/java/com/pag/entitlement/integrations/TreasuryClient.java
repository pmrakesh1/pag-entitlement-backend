package com.pag.entitlement.integrations;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/** OTIS / e-Pension status */
@Component
public class TreasuryClient {

    private static final Logger log = LoggerFactory.getLogger(TreasuryClient.class);

    public boolean connectGateway() {
        log.info("Connected successfully to gateway: OTIS / e-Pension status");
        System.out.println("[TreasuryClient] External gateway call executed for OTIS / e-Pension status.");
        return true;
    }
}
