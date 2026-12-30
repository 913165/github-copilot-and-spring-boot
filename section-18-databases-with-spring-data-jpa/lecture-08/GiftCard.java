package com.cityshop;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class GiftCard {
    @Id
    private String id;

    private String owner;

    private int balance;

    public GiftCard() {
    }

    public GiftCard(String id, String owner, int balance) {
        this.id = id;
        this.owner = owner;
        this.balance = balance;
    }

    public void take(int amount) {
        if (amount <= 0 || amount > balance) {
            throw new IllegalArgumentException("Invalid amount");
        }
        balance -= amount;
    }

    public void add(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }
        balance = Math.addExact(balance, amount);
    }

    public String getId() {
        return id;
    }

    public String getOwner() {
        return owner;
    }

    public int getBalance() {
        return balance;
    }
}
