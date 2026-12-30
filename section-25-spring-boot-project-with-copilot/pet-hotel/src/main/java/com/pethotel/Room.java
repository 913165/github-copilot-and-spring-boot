package com.pethotel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "room")
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Species species;

    @Column(name = "nightly_price_rupees", nullable = false)
    private int nightlyPriceRupees;

    protected Room() {
    }

    public Room(String name, Species species, int nightlyPriceRupees) {
        this.name = name;
        this.species = species;
        this.nightlyPriceRupees = nightlyPriceRupees;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Species getSpecies() {
        return species;
    }

    public int getNightlyPriceRupees() {
        return nightlyPriceRupees;
    }
}
