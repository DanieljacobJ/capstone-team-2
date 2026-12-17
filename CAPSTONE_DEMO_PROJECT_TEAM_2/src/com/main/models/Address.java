package com.entity;

public class Address {
    private long id;
    private String street;
    private String city;
    private String State;
    private long pincode;
    Address(){}
    public Address(long id, String street, String city, String state, long pincode) {
        this.id = id;
        this.street = street;
        this.city = city;
        State = state;
        this.pincode = pincode;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return State;
    }

    public void setState(String state) {
        State = state;
    }

    public long getPincode() {
        return pincode;
    }

    public void setPincode(long pincode) {
        this.pincode = pincode;
    }

    @Override
    public String toString() {
        return "Address{" +
                "id=" + id +
                ", street='" + street + '\'' +
                ", city='" + city + '\'' +
                ", State='" + State + '\'' +
                ", pincode=" + pincode +
                '}';
    }
}
