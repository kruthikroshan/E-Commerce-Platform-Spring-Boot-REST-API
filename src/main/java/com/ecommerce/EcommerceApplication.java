package com.ecommerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class EcommerceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcommerceApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("   E-Commerce App Started Successfully!");
        System.out.println("   Swagger UI: http://localhost:8080/swagger-ui.html");
        System.out.println("   H2 Console: http://localhost:8080/h2-console");
        System.out.println("   API Docs:   http://localhost:8080/api-docs");
        System.out.println("========================================\n");
    }
}
