package com.entity;

public class Buyer {
    private long id;
    private String name;
    private Contact contact;
    private Product product;

    Buyer(){}

    public Buyer(long id, String name, Contact contact, Product product) {
        this.id = id;
        this.name = name;
        this.contact = contact;
        this.product = product;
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

    public Contact getContact() {
        return contact;
    }

    public void setContact(Contact contact) {
        this.contact = contact;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    @Override
    public String toString() {
        return "Buyer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", contact=" + contact +
                ", product=" + product +
                '}';
    }
}
