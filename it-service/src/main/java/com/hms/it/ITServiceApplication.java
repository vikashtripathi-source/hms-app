package com.hms.it;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication(scanBasePackages = {"com.hms.it", "com.hms.common"})
@EnableDiscoveryClient
public class ITServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ITServiceApplication.class, args);
    }
}
