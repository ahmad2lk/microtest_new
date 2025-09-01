package com.recipe.instructions;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;



@EnableFeignClients
@EnableDiscoveryClient
@SpringBootApplication
public class InstructionsApplication {

    public static void main(String[] args) {

        SpringApplication app = new SpringApplication(InstructionsApplication.class);
        app.setAllowBeanDefinitionOverriding(true);
        app.run(args);
    }

}
