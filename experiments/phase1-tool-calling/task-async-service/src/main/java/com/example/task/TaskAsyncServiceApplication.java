package com.example.task;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * Main Application Class
 * Async Task Processing Service with RocketMQ
 */
@EnableAsync
@SpringBootApplication
public class TaskAsyncServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(TaskAsyncServiceApplication.class, args);
    }
}
