package com.citybank;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Entity
@Table(name = "account")
public class Account {
    @Id
    private Long id;

    @Column(name = "owner")
    private String owner;

    private int balance;

    protected Account() {}

    public Long getId() { return id; }

    public String getOwner() { return owner; }

    public int getBalance() { return balance; }

    public void take(int amount) {
        if (amount > balance) {
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        }
        balance -= amount;
    }

    public void add(int amount) {
        if (amount > Integer.MAX_VALUE - balance) {
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        }
        balance += amount;
    }
}
