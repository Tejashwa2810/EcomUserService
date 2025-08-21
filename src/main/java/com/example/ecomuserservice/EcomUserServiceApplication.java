package com.example.ecomuserservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class EcomUserServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcomUserServiceApplication.class, args);
    }

}
