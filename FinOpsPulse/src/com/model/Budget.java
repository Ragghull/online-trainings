package com.model;

// Model class: one object = one row of the 'budget' table
public class Budget {
    private long id;
    private Team team; // object instead of foreign key team_id
    private double monthlyLimit;
    private int thresholdPct; // e.g. 80 = alert at 80% of the limit

    public Budget() {
    }

    public Budget(long id, Team team, double monthlyLimit, int thresholdPct) {
        this.id = id;
        this.team = team;
        this.monthlyLimit = monthlyLimit;
        this.thresholdPct = thresholdPct;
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

    public double getMonthlyLimit() {
        return monthlyLimit;
    }

    public void setMonthlyLimit(double monthlyLimit) {
        this.monthlyLimit = monthlyLimit;
    }

    public int getThresholdPct() {
        return thresholdPct;
    }

    public void setThresholdPct(int thresholdPct) {
        this.thresholdPct = thresholdPct;
    }

    @Override
    public String toString() {
        return "Budget{" +
                "id=" + id +
                ", team=" + team +
                ", monthlyLimit=" + monthlyLimit +
                ", thresholdPct=" + thresholdPct +
                '}';
    }
}
