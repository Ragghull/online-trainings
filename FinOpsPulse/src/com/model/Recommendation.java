package com.model;

// Model class: one object = one row of the 'recommendation' table
public class Recommendation {
    private long id;
    private Resource resource; // object instead of foreign key resource_id
    private String reason;
    private String status; // OPEN, DONE or IGNORED

    public Recommendation() {
    }

    public Recommendation(long id, Resource resource, String reason, String status) {
        this.id = id;
        this.resource = resource;
        this.reason = reason;
        this.status = status;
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

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Recommendation{" +
                "id=" + id +
                ", resource=" + resource +
                ", reason='" + reason + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
