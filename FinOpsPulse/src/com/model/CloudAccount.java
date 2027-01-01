package com.model;

// Model class: one object = one row of the 'cloud_account' table
public class CloudAccount {
    private long id;
    private String provider; // AWS, AZURE or GCP
    private String accountName;

    public CloudAccount() {
    }

    public CloudAccount(long id, String provider, String accountName) {
        this.id = id;
        this.provider = provider;
        this.accountName = accountName;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    @Override
    public String toString() {
        return "CloudAccount{" +
                "id=" + id +
                ", provider='" + provider + '\'' +
                ", accountName='" + accountName + '\'' +
                '}';
    }
}
