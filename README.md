# Cosmos Simple Test
Test application for demonstrating a Micronaut Azure Cosmos bug

## How to Run
1. Define the following environment variables:
- COSMOS_DB_HOST
- COSMOS_DB_MASTER_KEY
- COSMOS_DB_DATABASENAME

2. Run the application: `com.micronaut.example.Application`

## How to avoid the bug
In `build.gradle`, add the exclusion: 
```
implementation ('io.micronaut.azure:micronaut-azure-cosmos:5.11.0') {
    exclude group: "io.micronaut", module: "micronaut-core-bom"
}
```

This will prevent the automatic bump of the netty versions: 
Example:
```
io.netty:netty-handler:4.1.118.Final -> 4.2.2.Final
```
The netty bump version from `4.1.118.Final` to `4.2.2.Final` is causing the problem.

## How to use gatewayMode
Change to `.gatewayMode()` in `CosmosDBFactory`, line 25. This won't use the CosmosBD Direct Mode connection.

