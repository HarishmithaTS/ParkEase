package com.infosys.parkease;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("com.infosys.parkease")
public class ParkeaseApplication {

	public static void main(String[] args) {
		SpringApplication.run(ParkeaseApplication.class, args);
	}
}
