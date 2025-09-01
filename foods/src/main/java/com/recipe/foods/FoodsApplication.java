package com.recipe.foods;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;


@EnableFeignClients
@EnableDiscoveryClient
@SpringBootApplication
public class FoodsApplication {


    public static void main(String[] args) {


        SpringApplication app = new SpringApplication( FoodsApplication.class);
        app.setAllowBeanDefinitionOverriding(true);
        app.run(args);
    }

}
