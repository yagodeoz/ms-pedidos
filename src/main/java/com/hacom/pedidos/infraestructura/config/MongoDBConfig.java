package com.hacom.pedidos.infraestructura.config;

import com.mongodb.reactivestreams.client.MongoClient;
import com.mongodb.reactivestreams.client.MongoClients;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;

@Configuration
public class MongoDBConfig {

    private static final Logger log = LogManager.getLogger(MongoDBConfig.class);

    @Value("${mongodb.url}")
    private String mongodbUri;

    @Value("${mongodb.database}")
    private String mongodbDatabase;

    @Bean
    public MongoClient mongoClient() {
        log.info("Creando cliente reactivo de MongoDB. uri={}", mongodbUri);
        return MongoClients.create(mongodbUri);
    }

    @Bean
    public ReactiveMongoTemplate reactiveMongoTemplate(MongoClient mongoClient) {
        log.info("Inicializando ReactiveMongoTemplate para la base de datos {}", mongodbDatabase);
        return new ReactiveMongoTemplate(mongoClient, mongodbDatabase);
    }
}