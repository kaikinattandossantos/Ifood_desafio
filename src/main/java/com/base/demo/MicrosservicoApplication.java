package com.base.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableMongoRepositories
public class MicrosservicoApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicrosservicoApplication.class, args);
	}

}
