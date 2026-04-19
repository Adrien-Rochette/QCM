package com.example.QCMspringInitializr;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.example.QCMspringInitializr") // 🎯 La loupe de Spring
public class QcMspringInitializrApplication {

    public static void main(String[] args) {
        SpringApplication.run(QcMspringInitializrApplication.class, args);
    }
}