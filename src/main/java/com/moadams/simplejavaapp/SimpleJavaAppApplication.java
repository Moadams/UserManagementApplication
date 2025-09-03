package com.moadams.simplejavaapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SimpleJavaAppApplication {

    public static void main(String[] args) {

        SpringApplication.run(SimpleJavaAppApplication.class, args);
        System.out.println("Application started! Visit: http://localhost:8080");
    }

}
