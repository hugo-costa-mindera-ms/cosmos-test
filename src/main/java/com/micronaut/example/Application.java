package com.micronaut.example;

import com.micronaut.example.db.AppConfig;
import com.micronaut.example.db.AppConfigRepository;
import com.micronaut.example.db.CosmosDBConfig;
import com.micronaut.example.db.CosmosDBFactory;

public class Application {

    public static void main(String[] args) {
        CosmosDBConfig cosmosDBConfig = new CosmosDBConfig();
        cosmosDBConfig.setHost(System.getenv("COSMOS_DB_HOST"));
        cosmosDBConfig.setMasterKey(System.getenv("COSMOS_DB_MASTER_KEY"));
        cosmosDBConfig.setDatabaseName(System.getenv("COSMOS_DB_DATABASENAME"));

        CosmosDBFactory cosmosDBFactory = new CosmosDBFactory(cosmosDBConfig);

        AppConfigRepository appConfigRepository = new AppConfigRepository(cosmosDBFactory.createCosmosAsyncConfigurationContainer());
        AppConfig appConfig = new AppConfig(appConfigRepository);
        appConfig.getConfig();
    }
}