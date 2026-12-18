package com.model;

// model class for address table
// private fields + getters/setters (encapsulation)
public class Address {
    private long id;
    private String city;
    private String state;
    private String pincode;

    // default constructor
    public Address() {
    }

    // constructor with all fields
    public Address(long id, String city, String state, String pincode) {
        this.id = id;
        this.city = city;
        this.state = state;
        this.pincode = pincode;
    }

    // getters and setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    // toString for printing the object
    @Override
    public String toString() {
        return "Address{" +
                "id=" + id +
                ", city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", pincode='" + pincode + '\'' +
                '}';
    }
}

