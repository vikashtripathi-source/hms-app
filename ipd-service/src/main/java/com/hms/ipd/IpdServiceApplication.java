package com.hms.ipd;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class IpdServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(IpdServiceApplication.class, args);
    }
}
