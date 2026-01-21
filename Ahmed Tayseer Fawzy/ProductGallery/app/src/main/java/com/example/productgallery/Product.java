package com.example.productgallery;

public class Product {
    private String title;
    private double price;
    private String brand;
    private String description;
    private double rating;
    private String thumbnail;

    // Getters
    public String getTitle() { return title; }
    public double getPrice() { return price; }
    public String getBrand() { return brand; }
    public String getDescription() { return description; }
    public float getRating() { return (float) rating; }
    public String getThumbnail() { return thumbnail; }
}