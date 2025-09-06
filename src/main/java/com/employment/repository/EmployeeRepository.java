package com.employment.repository;

import com.employment.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Employee entity
 * 
 * This interface demonstrates:
 * - Spring Data JPA repository pattern
 * - Custom query methods
 * - Method naming conventions
 * - Optional return types for null safety
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    
    /**
     * Find employee by email
     * @param email the email to search for
     * @return Optional containing the employee if found
     */
    Optional<Employee> findByEmail(String email);
    
    /**
     * Find all active employees
     * @return list of active employees
     */
    List<Employee> findByIsActiveTrue();
    
    /**
     * Find employees by department
     * @param department the department to search for
     * @return list of employees in the department
     */
    List<Employee> findByDepartment(String department);
    
    /**
     * Find employees by department and active status
     * @param department the department to search for
     * @param isActive the active status
     * @return list of employees matching criteria
     */
    List<Employee> findByDepartmentAndIsActive(String department, Boolean isActive);
    
    /**
     * Find employees by salary range
     * @param minSalary minimum salary
     * @param maxSalary maximum salary
     * @return list of employees within salary range
     */
    List<Employee> findBySalaryBetween(Double minSalary, Double maxSalary);
    
    /**
     * Find employees by first name or last name (case insensitive)
     * @param firstName first name to search for
     * @param lastName last name to search for
     * @return list of employees matching the name criteria
     */
    List<Employee> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
            String firstName, String lastName);
    
    /**
     * Custom query to find employees with high salary
     * @param minSalary minimum salary threshold
     * @return list of employees with salary above threshold
     */
    @Query("SELECT e FROM Employee e WHERE e.salary >= :minSalary AND e.isActive = true")
    List<Employee> findHighEarners(@Param("minSalary") Double minSalary);
    
    /**
     * Custom query to count employees by department
     * @param department the department to count
     * @return number of employees in the department
     */
    @Query("SELECT COUNT(e) FROM Employee e WHERE e.department = :department AND e.isActive = true")
    Long countByDepartment(@Param("department") String department);
    
    /**
     * Check if email exists (excluding specific employee ID)
     * @param email the email to check
     * @param id the employee ID to exclude
     * @return true if email exists for another employee
     */
    @Query("SELECT COUNT(e) > 0 FROM Employee e WHERE e.email = :email AND e.id != :id")
    boolean existsByEmailAndIdNot(@Param("email") String email, @Param("id") Long id);
}


