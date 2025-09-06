package com.employment.config;

import com.employment.model.Employee;
import com.employment.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

/**
 * Data initializer to populate the database with sample data
 * 
 * This class demonstrates:
 * - CommandLineRunner interface
 * - Database seeding
 * - Sample data creation
 * - Development convenience
 */
@Component
public class DataInitializer implements CommandLineRunner {
    
    private final EmployeeRepository employeeRepository;
    
    @Autowired
    public DataInitializer(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    
    @Override
    public void run(String... args) throws Exception {
        // Only initialize if database is empty
        if (employeeRepository.count() == 0) {
            initializeSampleData();
            System.out.println("Sample data initialized successfully!");
        }
    }
    
    private void initializeSampleData() {
        // Engineering Team
        Employee emp1 = new Employee("John", "Doe", "john.doe@company.com", 
                                   "Engineering", "Senior Software Engineer", 
                                   LocalDate.of(2022, 1, 15), 95000.0);
        emp1.setPhone("+1-555-0101");
        employeeRepository.save(emp1);
        
        Employee emp2 = new Employee("Jane", "Smith", "jane.smith@company.com", 
                                   "Engineering", "Software Engineer", 
                                   LocalDate.of(2022, 3, 20), 85000.0);
        emp2.setPhone("+1-555-0102");
        employeeRepository.save(emp2);
        
        Employee emp3 = new Employee("Mike", "Johnson", "mike.johnson@company.com", 
                                   "Engineering", "Tech Lead", 
                                   LocalDate.of(2021, 8, 10), 110000.0);
        emp3.setPhone("+1-555-0103");
        employeeRepository.save(emp3);
        
        Employee emp4 = new Employee("Sarah", "Wilson", "sarah.wilson@company.com", 
                                   "Engineering", "DevOps Engineer", 
                                   LocalDate.of(2022, 6, 5), 90000.0);
        emp4.setPhone("+1-555-0104");
        employeeRepository.save(emp4);
        
        // HR Team
        Employee emp5 = new Employee("Emily", "Brown", "emily.brown@company.com", 
                                   "HR", "HR Manager", 
                                   LocalDate.of(2021, 12, 1), 75000.0);
        emp5.setPhone("+1-555-0105");
        employeeRepository.save(emp5);
        
        Employee emp6 = new Employee("David", "Davis", "david.davis@company.com", 
                                   "HR", "HR Specialist", 
                                   LocalDate.of(2023, 2, 14), 65000.0);
        emp6.setPhone("+1-555-0106");
        employeeRepository.save(emp6);
        
        // Finance Team
        Employee emp7 = new Employee("Lisa", "Anderson", "lisa.anderson@company.com", 
                                   "Finance", "Finance Manager", 
                                   LocalDate.of(2021, 9, 15), 80000.0);
        emp7.setPhone("+1-555-0107");
        employeeRepository.save(emp7);
        
        Employee emp8 = new Employee("Robert", "Taylor", "robert.taylor@company.com", 
                                   "Finance", "Financial Analyst", 
                                   LocalDate.of(2022, 11, 8), 70000.0);
        emp8.setPhone("+1-555-0108");
        employeeRepository.save(emp8);
        
        // Marketing Team
        Employee emp9 = new Employee("Amanda", "Thomas", "amanda.thomas@company.com", 
                                   "Marketing", "Marketing Manager", 
                                   LocalDate.of(2022, 4, 22), 78000.0);
        emp9.setPhone("+1-555-0109");
        employeeRepository.save(emp9);
        
        Employee emp10 = new Employee("Chris", "Garcia", "chris.garcia@company.com", 
                                    "Marketing", "Marketing Specialist", 
                                    LocalDate.of(2023, 1, 30), 60000.0);
        emp10.setPhone("+1-555-0110");
        employeeRepository.save(emp10);
        
        // Sales Team
        Employee emp11 = new Employee("Jennifer", "Martinez", "jennifer.martinez@company.com", 
                                    "Sales", "Sales Manager", 
                                    LocalDate.of(2021, 11, 3), 85000.0);
        emp11.setPhone("+1-555-0111");
        employeeRepository.save(emp11);
        
        Employee emp12 = new Employee("Kevin", "Lee", "kevin.lee@company.com", 
                                    "Sales", "Sales Representative", 
                                    LocalDate.of(2022, 7, 18), 55000.0);
        emp12.setPhone("+1-555-0112");
        employeeRepository.save(emp12);
        
        // Inactive employee example
        Employee emp13 = new Employee("Mark", "White", "mark.white@company.com", 
                                    "Operations", "Operations Manager", 
                                    LocalDate.of(2020, 5, 12), 70000.0);
        emp13.setPhone("+1-555-0113");
        emp13.setIsActive(false);
        employeeRepository.save(emp13);
    }
}

