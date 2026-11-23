package com.project.appointmentbooking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@SpringBootApplication
public class AppointmentbookingApplication {

	public static void main(String[] args) {
		SpringApplication.run(AppointmentbookingApplication.class, args);
	}

	@GetMapping({"/", "/project"})
	public String sayHello() {
		return "Welcome to appointment booking system";

	}

	@GetMapping("/health")
	public Map<String, String> health() {
		return Map.of("status", "UP");
	}

}