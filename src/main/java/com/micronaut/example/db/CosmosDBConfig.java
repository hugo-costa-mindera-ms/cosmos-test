package com.micronaut.example.db;

public class CosmosDBConfig {

    private String host;
    private String masterKey;
    private String databaseName;

    public String getDatabaseName() {
        return databaseName;
    }

    public String getHost() {
        return host;
    }

    public String getMasterKey() {
        return masterKey;
    }

    public void setDatabaseName(String databaseName) {
        this.databaseName = databaseName;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public void setMasterKey(String masterKey) {
        this.masterKey = masterKey;
    }
}
