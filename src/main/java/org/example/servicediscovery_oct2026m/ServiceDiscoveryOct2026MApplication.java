package org.example.servicediscovery_oct2026m;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class ServiceDiscoveryOct2026MApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServiceDiscoveryOct2026MApplication.class, args);
    }

}
