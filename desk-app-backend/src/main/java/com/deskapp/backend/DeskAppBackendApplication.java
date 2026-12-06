package com.deskapp.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class DeskAppBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(DeskAppBackendApplication.class, args);
	}

}
