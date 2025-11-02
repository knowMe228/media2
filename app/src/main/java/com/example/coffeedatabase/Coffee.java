package com.example.coffeedatabase;

public class Coffee {
    private int id;
    private String brand;
    private String packaging; // "пакет" or "стекло"
    private int mass; // in grams
    private int price; // in rubles

    // No-argument constructor (required for database operations)
    public Coffee() {
    }

    // Constructor
    public Coffee(int id, String brand, String packaging, int mass, int price) {
        this.id = id;
        this.brand = brand;
        this.packaging = packaging;
        this.mass = mass;
        this.price = price;
    }

    // Constructor without ID (for new entries)
    public Coffee(String brand, String packaging, int mass, int price) {
        this.brand = brand;
        this.packaging = packaging;
        this.mass = mass;
        this.price = price;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getPackaging() {
        return packaging;
    }

    public void setPackaging(String packaging) {
        this.packaging = packaging;
    }

    public int getMass() {
        return mass;
    }

    public void setMass(int mass) {
        this.mass = mass;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}