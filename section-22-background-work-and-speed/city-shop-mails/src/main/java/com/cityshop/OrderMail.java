package com.cityshop;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.Instant;

@Entity
public class OrderMail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long orderId;
    private String email;
    private String text;
    @Enumerated(EnumType.STRING)
    private MailStatus status = MailStatus.WAITING;
    private int attempts;
    private Instant nextTry = Instant.now();

    protected OrderMail() {
    }

    public OrderMail(Long orderId, String email, String text) {
        this.orderId = orderId;
        this.email = email;
        this.text = text;
    }

    public void sent() {
        status = MailStatus.SENT;
    }

    public void sendingFailed() {
        attempts++;
        if (attempts >= 4) {
            status = MailStatus.FAILED;
        } else {
            long seconds = 5L << (attempts - 1);
            nextTry = Instant.now().plusSeconds(seconds);
        }
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getText() {
        return text;
    }

    public MailStatus getStatus() {
        return status;
    }

    public int getAttempts() {
        return attempts;
    }
}
