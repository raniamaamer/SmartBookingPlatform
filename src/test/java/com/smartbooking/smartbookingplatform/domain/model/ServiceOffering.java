package com.smartbooking.smartbookingplatform.domain.model;

public class ServiceOffering {
    private String id;
    private String name;
    private String category;
    private double price;

    public ServiceOffering(String id, String name, String category, double price) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public String getCategory() { return category; }
    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
}