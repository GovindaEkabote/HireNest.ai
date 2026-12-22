package com.hirenest.ai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class HirenestAiServiceRegistryApplication {

	public static void main(String[] args) {

        SpringApplication.run(HirenestAiServiceRegistryApplication.class, args);
        System.out.println("Hirenest Ai Service Registry Started..");
	}

}
