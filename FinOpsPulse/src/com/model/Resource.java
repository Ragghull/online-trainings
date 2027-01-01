package com.model;

// Model class: one object = one row of the 'resource' table
public class Resource {
    private long id;
    private String resourceName;
    private String resourceType; // VM, DATABASE or STORAGE
    private CloudAccount cloudAccount; // object instead of foreign key cloud_account_id
    private Team team; // object instead of foreign key team_id; null = untagged

    public Resource() {
    }

    public Resource(long id, String resourceName, String resourceType, CloudAccount cloudAccount, Team team) {
        this.id = id;
        this.resourceName = resourceName;
        this.resourceType = resourceType;
        this.cloudAccount = cloudAccount;
        this.team = team;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getResourceName() {
        return resourceName;
    }

    public void setResourceName(String resourceName) {
        this.resourceName = resourceName;
    }

    public String getResourceType() {
        return resourceType;
    }

    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }

    public CloudAccount getCloudAccount() {
        return cloudAccount;
    }

    public void setCloudAccount(CloudAccount cloudAccount) {
        this.cloudAccount = cloudAccount;
    }

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    @Override
    public String toString() {
        return "Resource{" +
                "id=" + id +
                ", resourceName='" + resourceName + '\'' +
                ", resourceType='" + resourceType + '\'' +
                ", cloudAccount=" + cloudAccount +
                ", team=" + team +
                '}';
    }
}
