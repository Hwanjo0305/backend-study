package com.backendstudy.day26;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.backendstudy")
@EntityScan(basePackages = {
    "com.backendstudy.day37",
    "com.backendstudy.day40",
    "com.backendstudy.day41",
    "com.backendstudy.day42"
})
@EnableJpaRepositories(basePackages = {
    "com.backendstudy.day38",
    "com.backendstudy.day40",
    "com.backendstudy.day41",
    "com.backendstudy.day42"
})
public class Day26Application {

    public static void main(String[] args) {
        SpringApplication.run(Day26Application.class, args);
    }
}