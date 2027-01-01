package com.model;

// Model class: one object = one row of the 'team' table
public class Team {
    private long id;
    private String teamName;
    private User user; // object instead of foreign key user_id
    private Contact contact; // object instead of foreign key contact_id

    public Team() {
    }

    public Team(long id, String teamName, User user, Contact contact) {
        this.id = id;
        this.teamName = teamName;
        this.user = user;
        this.contact = contact;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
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

    @Override
    public String toString() {
        return "Team{" +
                "id=" + id +
                ", teamName='" + teamName + '\'' +
                ", user=" + user +
                ", contact=" + contact +
                '}';
    }
}
