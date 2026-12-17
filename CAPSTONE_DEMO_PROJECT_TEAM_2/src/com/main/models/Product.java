package com.entity;

public class Product {
    private long id;
    private String name;
    private String category;
    private String description;
    private double expectedPrice;

    Product(){}

    public Product(long id, String name, String category, String description, double expectedPrice) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.description = description;
        this.expectedPrice = expectedPrice;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getExpectedPrice() {
        return expectedPrice;
    }

    public void setExpectedPrice(double expectedPrice) {
        this.expectedPrice = expectedPrice;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", description='" + description + '\'' +
                ", expectedPrice=" + expectedPrice +
                '}';
    }
}
