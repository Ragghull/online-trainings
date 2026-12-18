package com.model;


import com.enums.Role;

// model class for user table
// private fields + getters/setters (encapsulation)
public class User {
    private long id;
    private String username;
    private String password;
    // role is an enum
    private Role role;
    private boolean isActive;

    // default constructor
    public User() {
    }

    // constructor with all fields
    public User(long id, String username, Role role, String password, boolean isActive) {
        this.id = id;
        this.username = username;
        this.role = role;
        this.password = password;
        this.isActive = isActive;
    }

    // constructor with all fields
    public User(String username, String password, Role role, boolean isActive) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.isActive = isActive;
    }

    // getters and setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    // toString for printing the object
    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", role=" + role +
                ", isActive=" + isActive +
                '}';
    }
}