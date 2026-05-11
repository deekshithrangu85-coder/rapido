package com.example.rapido;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class RapidoApplication {

	public static void main(String[] args) {
		SpringApplication.run(RapidoApplication.class, args);
	}
}