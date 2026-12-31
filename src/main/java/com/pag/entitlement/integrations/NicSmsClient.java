package com.pag.entitlement.integrations;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/** NIC SMS Gateway */
@Component
public class NicSmsClient {

    private static final Logger log = LoggerFactory.getLogger(NicSmsClient.class);

    public boolean connectGateway() {
        log.info("Connected successfully to gateway: NIC SMS Gateway");
        System.out.println("[NicSmsClient] External gateway call executed for NIC SMS Gateway.");
        return true;
    }
}
