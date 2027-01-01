package com.model;

import java.time.LocalDate;

// Model class: one object = one row of the 'alert' table
public class Alert {
    private long id;
    private Team team; // object instead of foreign key team_id
    private String message;
    private LocalDate alertDate; // DATE in MySQL

    public Alert() {

    }

    public Alert(long id, Team team, String message, LocalDate alertDate) {
        this.id = id;
        this.team = team;
        this.message = message;
        this.alertDate = alertDate;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDate getAlertDate() {
        return alertDate;
    }

    public void setAlertDate(LocalDate alertDate) {
        this.alertDate = alertDate;
    }

    @Override
    public String toString() {
        return "Alert{" +
                "id=" + id +
                ", team=" + team +
                ", message='" + message + '\'' +
                ", alertDate=" + alertDate +
                '}';
    }
}
