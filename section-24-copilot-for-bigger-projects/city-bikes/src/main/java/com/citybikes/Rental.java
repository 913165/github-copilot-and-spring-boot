package com.citybikes;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Version;
import java.time.LocalDateTime;

@Entity
public class Rental {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Bike bike;
    private String customer;
    private LocalDateTime startedAt;
    private LocalDateTime endedAt;
    private int price;
    private boolean discounted;

    @Version
    private long version;

    protected Rental() {
    }

    public Rental(Bike bike, String customer, LocalDateTime startedAt) {
        this.bike = bike;
        this.customer = customer;
        this.startedAt = startedAt;
    }

    public void finish(LocalDateTime endedAt, int price) {
        this.endedAt = endedAt;
        this.price = price;
        bike.bringBack();
    }

    public void applyDiscount(int percent) {
        if (percent < 1 || percent > 50) {
            throw new IllegalArgumentException(
                    "Discount must be between 1 and 50 percent");
        }
        if (endedAt == null) {
            throw new IllegalStateException("Rental has not ended");
        }
        if (discounted) {
            throw new IllegalStateException(
                    "Rental has already been discounted");
        }

        price = Math.toIntExact(price - (long) price * percent / 100);
        discounted = true;
    }

    public Long getId() {
        return id;
    }

    public Bike getBike() {
        return bike;
    }

    public String getCustomer() {
        return customer;
    }

    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    public LocalDateTime getEndedAt() {
        return endedAt;
    }

    public int getPrice() {
        return price;
    }
}
