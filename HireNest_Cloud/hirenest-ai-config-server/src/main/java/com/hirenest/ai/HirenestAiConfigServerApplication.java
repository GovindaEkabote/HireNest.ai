package com.hirenest.ai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class HirenestAiConfigServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(HirenestAiConfigServerApplication.class, args);
	}

}
