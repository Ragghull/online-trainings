package com.model;

// model class for learner table
// private fields + getters/setters (encapsulation)
public class Learner{
    private long id;
    private String name;

    // has-a: User object instead of user_id
    private User user; // Reference of User instead of foreign key user_id
    // has-a: Contact object instead of contact_id
    private Contact contact;
    // has-a: Address object instead of address_id
    private Address address;

    // default constructor
    public Learner() {
    }

    // constructor with all fields
    public Learner(long id, String name, User user, Contact contact, Address address) {
        this.id = id;
        this.name = name;
        this.user = user;
        this.contact = contact;
        this.address = address;
    }

    // getters and setters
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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Contact getContact() {
        return contact;
    }

    public void setContact(Contact contact) {
        this.contact = contact;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    // toString for printing the object
    @Override
    public String toString() {
        return "Learner{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", user=" + user +
                ", contact=" + contact +
                ", address=" + address +
                '}';
    }
}