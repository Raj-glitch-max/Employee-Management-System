package com.employment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main application class for Employee Management System
 * 
 * This is a Spring Boot application that provides a comprehensive
 * employee management system with web interface and REST API.
 */
@SpringBootApplication
public class EmployeeManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmployeeManagementApplication.class, args);
        System.out.println("\n==========================================");
        System.out.println("Employee Management System Started!");
        System.out.println("Web Interface: http://localhost:8080");
        System.out.println("H2 Database Console: http://localhost:8080/h2-console");
        System.out.println("==========================================\n");
    }
}


