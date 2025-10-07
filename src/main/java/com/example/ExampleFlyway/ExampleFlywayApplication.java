package com.example.ExampleFlyway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ExampleFlywayApplication {
    public static void main(String[] args) {
//        # Dev (H2)
//        mvn spring-boot:run -Dspring-boot.run.profiles=dev
//
//        # Prod (Oracle)
//        mvn spring-boot:run -Dspring-boot.run.profiles=prod

        SpringApplication.run(ExampleFlywayApplication.class, args);
    }
}
