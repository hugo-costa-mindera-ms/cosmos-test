package com.micronaut.example.db;

import com.azure.cosmos.ConsistencyLevel;
import com.azure.cosmos.CosmosAsyncClient;
import com.azure.cosmos.CosmosAsyncContainer;
import com.azure.cosmos.CosmosAsyncDatabase;
import com.azure.cosmos.CosmosClientBuilder;

import java.util.Optional;

public class CosmosDBFactory {
    private static final ConsistencyLevel DEFAULT_CONSISTENCY_LEVEL = ConsistencyLevel.SESSION;
    private final CosmosDBConfig configuration;

    public CosmosDBFactory(CosmosDBConfig configuration) {
        this.configuration = configuration;
    }

    public CosmosAsyncContainer createCosmosAsyncConfigurationContainer() {
        CosmosAsyncClient client = new CosmosClientBuilder()
                .endpoint(configuration.getHost())
                .key(configuration.getMasterKey())
                .consistencyLevel(DEFAULT_CONSISTENCY_LEVEL)
                .contentResponseOnWriteEnabled(true)
                .directMode()
                .buildAsyncClient();

        CosmosAsyncDatabase asyncDatabase = client.getDatabase(Optional.ofNullable(
                        client.createDatabaseIfNotExists(configuration.getDatabaseName()).toFuture().join())
                .orElseThrow(RuntimeException::new)
                .getProperties()
                .getId());

        return asyncDatabase.getContainer(
                Optional.ofNullable(
                                asyncDatabase
                                        .createContainerIfNotExists("StoreConfiguration", "/storeId")
                                        .toFuture()
                                        .join())
                        .orElseThrow(RuntimeException::new)
                        .getProperties()
                        .getId());
    }
}
