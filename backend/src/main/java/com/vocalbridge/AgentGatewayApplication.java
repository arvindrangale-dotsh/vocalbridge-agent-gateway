package com.vocalbridge;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.retry.annotation.EnableRetry;

@SpringBootApplication
@EnableRetry
public class AgentGatewayApplication {
    public static void main(String[] args) {
        SpringApplication.run(AgentGatewayApplication.class, args);
    }
}
