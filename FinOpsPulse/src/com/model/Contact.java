package com.model;

// Model class: one object = one row of the 'contact' table
public class Contact {
    private long id;
    private String primaryContact;
    private String mainEmail;

    public Contact() {
    }

    public Contact(long id, String primaryContact, String mainEmail) {
        this.id = id;
        this.primaryContact = primaryContact;
        this.mainEmail = mainEmail;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getPrimaryContact() {
        return primaryContact;
    }

    public void setPrimaryContact(String primaryContact) {
        this.primaryContact = primaryContact;
    }

    public String getMainEmail() {
        return mainEmail;
    }

    public void setMainEmail(String mainEmail) {
        this.mainEmail = mainEmail;
    }

    @Override
    public String toString() {
        return "Contact{" +
                "id=" + id +
                ", primaryContact='" + primaryContact + '\'' +
                ", mainEmail='" + mainEmail + '\'' +
                '}';
    }
}
