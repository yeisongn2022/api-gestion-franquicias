package com.prueba.api_franquicias;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableReactiveMongoRepositories;

@SpringBootApplication
@EnableReactiveMongoRepositories(basePackages = "com.prueba.api_franquicias.dominio.repositorio")
public class ApiFranquiciasApplication {
    public static void main(String[] args) {
        SpringApplication.run(ApiFranquiciasApplication.class, args);
    }
}
