package com.ttnbootcamp.springboot_assignment;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringbootAssignmentApplication implements CommandLineRunner {

	@Value("${app.name}")
	private String appName;

	@Value("${app.version}")
	private String appVersion;

	public static void main(String[] args) {
		SpringApplication.run(SpringbootAssignmentApplication.class, args);
	}

	@Override
	public void run(String... args) {
		System.out.println("App Name: " + appName);
		System.out.println("App Version: " + appVersion);
	}
}
