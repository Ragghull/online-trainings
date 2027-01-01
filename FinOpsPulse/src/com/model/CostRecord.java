package com.model;

import java.time.LocalDate;

// Model class: one object = one row of the 'cost_record' table
public class CostRecord {
    private long id;
    private Resource resource; // object instead of foreign key resource_id
    private LocalDate costDate; // DATE in MySQL
    private double amount;
    private double avgUtilisation; // 0 to 100

    public CostRecord() {
    }

    public CostRecord(long id, Resource resource, LocalDate costDate, double amount, double avgUtilisation) {
        this.id = id;
        this.resource = resource;
        this.costDate = costDate;
        this.amount = amount;
        this.avgUtilisation = avgUtilisation;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Resource getResource() {
        return resource;
    }

    public void setResource(Resource resource) {
        this.resource = resource;
    }

    public LocalDate getCostDate() {
        return costDate;
    }

    public void setCostDate(LocalDate costDate) {
        this.costDate = costDate;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getAvgUtilisation() {
        return avgUtilisation;
    }

    public void setAvgUtilisation(double avgUtilisation) {
        this.avgUtilisation = avgUtilisation;
    }

    @Override
    public String toString() {
        return "CostRecord{" +
                "id=" + id +
                ", resource=" + resource +
                ", costDate=" + costDate +
                ", amount=" + amount +
                ", avgUtilisation=" + avgUtilisation +
                '}';
    }
}
