package com.auth.Security;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * SecurityApplication - Main Spring Boot Application Class
 * 
 * @SpringBootApplication: A convenience annotation that combines three annotations:
 * 1. @Configuration: Marks this class as a source of bean definitions
 * 2. @EnableAutoConfiguration: Enables Spring Boot's auto-configuration mechanism
 *    - Automatically configures beans based on classpath, properties, and other beans
 *    - Reduces boilerplate configuration code
 * 3. @ComponentScan: Enables component scanning to find and register Spring components
 *    - Scans the package and sub-packages for @Component, @Service, @Repository, etc.
 * 
 * This is the entry point of the Spring Boot application. When the application starts,
 * Spring Boot will:
 * - Initialize the Spring Application Context
 * - Load all configuration classes (like SecurityConfig)
 * - Register all beans and components
 * - Start the embedded web server (Tomcat by default)
 * - Make the application ready to handle HTTP requests
 */
@SpringBootApplication
public class SecurityApplication {

	/**
	 * main() - Application Entry Point
	 * 
	 * This is the standard Java main method that serves as the entry point for the application.
	 * 
	 * SpringApplication.run():
	 * - Creates the Spring Application Context
	 * - Registers all @Configuration classes
	 * - Initializes all @Bean methods
	 * - Starts the embedded web server
	 * - Registers all @RestController, @Service, @Repository components
	 * - Applies security configuration from SecurityConfig
	 * - Makes the application ready to accept HTTP requests
	 * 
	 * @param args Command-line arguments passed to the application
	 */
	public static void main(String[] args) {
		SpringApplication.run(SecurityApplication.class, args);
	}

}
