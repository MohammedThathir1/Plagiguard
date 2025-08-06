package com.plagiguard.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.plagiguard")
@EntityScan(basePackages = "com.plagiguard.entity")
@EnableJpaRepositories(basePackages = "com.plagiguard.repository")
public class PlagiguardApplication {
    public static void main(String[] args) {
        SpringApplication.run(PlagiguardApplication.class, args);
    }
}
