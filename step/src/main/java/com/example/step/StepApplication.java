package com.example.step;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;


@EnableFeignClients
@EnableDiscoveryClient
@SpringBootApplication
public class StepApplication {

	public static void main(String[] args) {


		SpringApplication app = new SpringApplication(StepApplication.class);
		app.setAllowBeanDefinitionOverriding(true);
		app.run(args);
	}

}
