package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class WebhookTaskApplication implements CommandLineRunner {

    @Autowired
    private WebhookService service;

    public static void main(String[] args) {
        SpringApplication.run(WebhookTaskApplication.class, args);
    }

    @Override
    public void run(String... args) {
        service.executeFlow();   // THIS LINE IS IMPORTANT
    }
}