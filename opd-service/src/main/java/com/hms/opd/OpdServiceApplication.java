package com.hms.opd;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class OpdServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OpdServiceApplication.class, args);
    }
}
