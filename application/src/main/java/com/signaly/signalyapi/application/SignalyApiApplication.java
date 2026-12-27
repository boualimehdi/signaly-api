package com.signaly.signalyapi.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.signaly.signalyapi")
public class SignalyApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(SignalyApiApplication.class, args);
	}

}
