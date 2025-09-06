package com.employment.service;

import com.employment.model.Employee;
import com.employment.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service class for Employee business logic
 * 
 * This class demonstrates:
 * - Service layer pattern
 * - Transaction management
 * - Business logic encapsulation
 * - Error handling
 * - Clean separation of concerns
 */
@Service
@Transactional
public class EmployeeService {
    
    private final EmployeeRepository employeeRepository;
    
    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    
    /**
     * Get all employees
     * @return list of all employees
     */
    @Transactional(readOnly = true)
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
    
    /**
     * Get all active employees
     * @return list of active employees
     */
    @Transactional(readOnly = true)
    public List<Employee> getActiveEmployees() {
        return employeeRepository.findByIsActiveTrue();
    }
    
    /**
     * Get employee by ID
     * @param id the employee ID
     * @return Optional containing the employee if found
     */
    @Transactional(readOnly = true)
    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }
    
    /**
     * Get employee by email
     * @param email the employee email
     * @return Optional containing the employee if found
     */
    @Transactional(readOnly = true)
    public Optional<Employee> getEmployeeByEmail(String email) {
        return employeeRepository.findByEmail(email);
    }
    
    /**
     * Get employees by department
     * @param department the department name
     * @return list of employees in the department
     */
    @Transactional(readOnly = true)
    public List<Employee> getEmployeesByDepartment(String department) {
        return employeeRepository.findByDepartment(department);
    }
    
    /**
     * Search employees by name
     * @param searchTerm the search term
     * @return list of employees matching the search term
     */
    @Transactional(readOnly = true)
    public List<Employee> searchEmployeesByName(String searchTerm) {
        return employeeRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
                searchTerm, searchTerm);
    }
    
    /**
     * Get employees by salary range
     * @param minSalary minimum salary
     * @param maxSalary maximum salary
     * @return list of employees within salary range
     */
    @Transactional(readOnly = true)
    public List<Employee> getEmployeesBySalaryRange(Double minSalary, Double maxSalary) {
        return employeeRepository.findBySalaryBetween(minSalary, maxSalary);
    }
    
    /**
     * Save employee (create or update)
     * @param employee the employee to save
     * @return the saved employee
     */
    public Employee saveEmployee(Employee employee) {
        // Check if email already exists for another employee
        if (employee.getId() != null) {
            boolean emailExists = employeeRepository.existsByEmailAndIdNot(
                    employee.getEmail(), employee.getId());
            if (emailExists) {
                throw new IllegalArgumentException("Email already exists for another employee");
            }
        } else {
            // For new employees, check if email exists
            if (employeeRepository.findByEmail(employee.getEmail()).isPresent()) {
                throw new IllegalArgumentException("Email already exists");
            }
        }
        
        return employeeRepository.save(employee);
    }
    
    /**
     * Update employee
     * @param id the employee ID
     * @param employeeDetails the updated employee details
     * @return the updated employee
     * @throws IllegalArgumentException if employee not found
     */
    public Employee updateEmployee(Long id, Employee employeeDetails) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found with id: " + id));
        
        // Check if email already exists for another employee
        boolean emailExists = employeeRepository.existsByEmailAndIdNot(
                employeeDetails.getEmail(), id);
        if (emailExists) {
            throw new IllegalArgumentException("Email already exists for another employee");
        }
        
        employee.setFirstName(employeeDetails.getFirstName());
        employee.setLastName(employeeDetails.getLastName());
        employee.setEmail(employeeDetails.getEmail());
        employee.setDepartment(employeeDetails.getDepartment());
        employee.setPosition(employeeDetails.getPosition());
        employee.setHireDate(employeeDetails.getHireDate());
        employee.setSalary(employeeDetails.getSalary());
        employee.setPhone(employeeDetails.getPhone());
        employee.setIsActive(employeeDetails.getIsActive());
        
        return employeeRepository.save(employee);
    }
    
    /**
     * Delete employee (soft delete)
     * @param id the employee ID
     * @throws IllegalArgumentException if employee not found
     */
    public void deleteEmployee(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found with id: " + id));
        
        employee.setIsActive(false);
        employeeRepository.save(employee);
    }
    
    /**
     * Permanently delete employee
     * @param id the employee ID
     * @throws IllegalArgumentException if employee not found
     */
    public void permanentlyDeleteEmployee(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new IllegalArgumentException("Employee not found with id: " + id);
        }
        employeeRepository.deleteById(id);
    }
    
    /**
     * Get employee count by department
     * @param department the department name
     * @return number of employees in the department
     */
    @Transactional(readOnly = true)
    public Long getEmployeeCountByDepartment(String department) {
        return employeeRepository.countByDepartment(department);
    }
    
    /**
     * Get high earners
     * @param minSalary minimum salary threshold
     * @return list of high earning employees
     */
    @Transactional(readOnly = true)
    public List<Employee> getHighEarners(Double minSalary) {
        return employeeRepository.findHighEarners(minSalary);
    }
}


