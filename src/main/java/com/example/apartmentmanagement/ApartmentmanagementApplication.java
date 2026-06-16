package com.example.apartmentmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;

@EnableAsync
@SpringBootApplication
@EnableScheduling

public class ApartmentmanagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApartmentmanagementApplication.class, args);
	}

}
