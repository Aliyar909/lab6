package com.example.lab666;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.example.lab666")
@EnableJpaRepositories(basePackages = "com.example.lab666.repositories")
@EntityScan(basePackages = "com.example.lab666.entities")
public class Lab666Application {
    public static void main(String[] args) {
        SpringApplication.run(Lab666Application.class, args);
    }
}
