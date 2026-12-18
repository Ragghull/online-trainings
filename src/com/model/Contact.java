package com.model;

// model class for contact table
// private fields + getters/setters (encapsulation)
public class Contact {
    private long id;
    private String primaryEmail;
    private String primaryContact;

    // default constructor
    public Contact() {
    }

    // constructor with all fields
    public Contact(long id, String primaryEmail, String primaryContact) {
        this.id = id;
        this.primaryEmail = primaryEmail;
        this.primaryContact = primaryContact;
    }

    // getters and setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getPrimaryEmail() {
        return primaryEmail;
    }

    public void setPrimaryEmail(String primaryEmail) {
        this.primaryEmail = primaryEmail;
    }

    public String getPrimaryContact() {
        return primaryContact;
    }

    public void setPrimaryContact(String primaryContact) {
        this.primaryContact = primaryContact;
    }

    // toString for printing the object
    @Override
    public String toString() {
        return "Contact{" +
                "id=" + id +
                ", primaryEmail='" + primaryEmail + '\'' +
                ", primaryContact='" + primaryContact + '\'' +
                '}';
    }
}
