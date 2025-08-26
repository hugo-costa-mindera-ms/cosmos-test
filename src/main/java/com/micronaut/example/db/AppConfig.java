package com.micronaut.example.db;

import org.json.simple.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Objects;

public class AppConfig {

  private static final String STORE_ID = "storeId";

  private final Logger log = LoggerFactory.getLogger(AppConfig.class);
  private final AppConfigRepository applicationRepository;

  public AppConfig(AppConfigRepository applicationRepository) {
    this.applicationRepository = applicationRepository;
  }

  public void getConfig() {
      List<JSONObject> jsonObjects = applicationRepository.readAllStoreConfiguration().block();
      Objects.requireNonNull(jsonObjects).forEach(p -> log.info("{}", p.get(STORE_ID)));
  }


}
