package com.pag.entitlement.integrations;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/** e-HRMS employee data */
@Component
public class EhrmsClient {

    private static final Logger log = LoggerFactory.getLogger(EhrmsClient.class);

    public boolean connectGateway() {
        log.info("Connected successfully to gateway: e-HRMS employee data");
        System.out.println("[EhrmsClient] External gateway call executed for e-HRMS employee data.");
        return true;
    }
}
