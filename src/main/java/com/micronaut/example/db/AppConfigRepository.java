package com.micronaut.example.db;

import com.azure.cosmos.CosmosAsyncContainer;
import com.azure.cosmos.models.CosmosQueryRequestOptions;
import org.json.simple.JSONObject;
import reactor.core.publisher.Mono;

import java.util.List;

public class AppConfigRepository {

    private final CosmosAsyncContainer cosmosAsyncContainer;

    public AppConfigRepository(CosmosAsyncContainer cosmosAsyncContainer) {
        this.cosmosAsyncContainer = cosmosAsyncContainer;
    }

    public Mono<List<JSONObject>> readAllStoreConfiguration() {
        return cosmosAsyncContainer
                .queryItems("select  * from c", new CosmosQueryRequestOptions(), JSONObject.class)
                .collectList();
    }

}
