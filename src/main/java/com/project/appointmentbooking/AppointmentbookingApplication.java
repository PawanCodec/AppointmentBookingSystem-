package com.project.appointmentbooking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/project")
@SpringBootApplication
public class AppointmentbookingApplication {

	public static void main(String[] args) {
		SpringApplication.run(AppointmentbookingApplication.class, args);
	}

	@GetMapping
	public String sayHello() {
		return "Welcome to medical appointment booking system";

	}
}