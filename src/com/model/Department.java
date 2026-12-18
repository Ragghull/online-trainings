package com.model;

// model class for department table
// private fields + getters/setters (encapsulation)
public class Department {
    private long id;
    private String name;

    // default constructor
    public Department() {
    }

    // constructor with all fields
    public Department(long id, String name) {
        this.id = id;
        this.name = name;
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

    // toString for printing the object
    @Override
    public String toString() {
        return "Department{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
