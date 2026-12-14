package com.example.eurekaserrver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class EurekaSerrverApplication {

    public static void main(String[] args) {
        SpringApplication.run(EurekaSerrverApplication.class, args);
    }

}
