package com.example.mcp.documentmanagement.config;

import com.example.mcp.documentmanagement.service.DocumentService;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initializeDocuments(
            DocumentService documentService) {

        return args -> {

            documentService.createDocument(
                    "Introduction to Java",
                    "Java",
                    """
                    Java is a high-level, object-oriented programming
                    language used to build enterprise applications.

                    Java supports platform independence through
                    the Java Virtual Machine.

                    Important Java concepts include OOP,
                    collections, exception handling,
                    multithreading and streams.
                    """
            );

            documentService.createDocument(
                    "Spring Boot Fundamentals",
                    "Spring Boot",
                    """
                    Spring Boot simplifies Java application
                    development.

                    It provides auto-configuration,
                    dependency injection, embedded servers
                    and production-ready features.

                    Spring Boot is commonly used to build
                    REST APIs and microservices.
                    """
            );

            documentService.createDocument(
                    "Microservices Architecture",
                    "Microservices",
                    """
                    Microservices architecture structures an
                    application as a collection of independently
                    deployable services.

                    Each service owns a specific business capability.

                    Communication can happen through REST APIs
                    or asynchronous messaging systems such as Kafka.
                    """
            );

            documentService.createDocument(
                    "Model Context Protocol",
                    "MCP",
                    """
                    Model Context Protocol is an open protocol
                    that standardizes communication between
                    AI applications and external systems.

                    MCP defines tools, resources and prompts.

                    Tools allow AI applications to perform actions.
                    Resources provide contextual information.
                    Prompts provide reusable instructions.
                    """
            );

            System.out.println(
                    "Sample documents initialized successfully!"
            );
        };
    }
}