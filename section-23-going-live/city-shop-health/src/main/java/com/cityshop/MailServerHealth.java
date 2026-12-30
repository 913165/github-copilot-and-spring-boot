package com.cityshop;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class MailServerHealth implements HealthIndicator {

    private final MailServer mailServer;
    private final String host;

    public MailServerHealth(MailServer mailServer,
            @Value("${shop.mail.host}") String host) {
        this.mailServer = mailServer;
        this.host = host;
    }

    @Override
    public Health health() {
        return (mailServer.isOnline() ? Health.up() : Health.down())
                .withDetail("host", host)
                .build();
    }
}
