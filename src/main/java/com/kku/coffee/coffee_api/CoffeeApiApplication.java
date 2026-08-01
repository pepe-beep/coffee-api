package com.kku.coffee.coffee_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.kku.coffee")
public class CoffeeApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(CoffeeApiApplication.class, args);
	}

}
