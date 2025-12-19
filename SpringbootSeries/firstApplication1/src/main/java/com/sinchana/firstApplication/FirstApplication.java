package com.sinchana.firstApplication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


/*
 * heart of application 
 *combination of 3 annotation
 *1)@componentScan:- 
 *2)@EnableAutoConfiguration
 *3)@springBootConfigurartion */

@SpringBootApplication
public class FirstApplication {

	public static void main(String[] args) {
		SpringApplication.run(FirstApplication.class, args);
	}
}
