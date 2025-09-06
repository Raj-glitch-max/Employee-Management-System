package com.employment.controller;

import com.employment.model.Employee;
import com.employment.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controller for Employee web interface and REST API
 * 
 * This class demonstrates:
 * - Spring MVC controller pattern
 * - REST API design
 * - Web interface integration
 * - Input validation
 * - Error handling
 * - Clean URL mapping
 */
@Controller
@RequestMapping("/employees")
public class EmployeeController {
    
    private final EmployeeService employeeService;
    
    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    
    // ==================== WEB INTERFACE ENDPOINTS ====================
    
    /**
     * Display all employees page
     */
    @GetMapping
    public String getAllEmployees(Model model) {
        List<Employee> employees = employeeService.getActiveEmployees();
        model.addAttribute("employees", employees);
        model.addAttribute("totalEmployees", employees.size());
        return "employees/list";
    }
    
    /**
     * Display add employee form
     */
    @GetMapping("/add")
    public String showAddEmployeeForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("isEdit", false);
        return "employees/form";
    }
    
    /**
     * Display edit employee form
     */
    @GetMapping("/edit/{id}")
    public String showEditEmployeeForm(@PathVariable Long id, Model model) {
        Optional<Employee> employee = employeeService.getEmployeeById(id);
        if (employee.isPresent()) {
            model.addAttribute("employee", employee.get());
            model.addAttribute("isEdit", true);
            return "employees/form";
        } else {
            return "redirect:/employees?error=Employee not found";
        }
    }
    
    /**
     * Process employee form submission (add or edit)
     */
    @PostMapping("/save")
    public String saveEmployee(@Valid @ModelAttribute Employee employee, 
                              BindingResult bindingResult, 
                              @RequestParam(required = false) Boolean isEdit,
                              Model model) {
        
        if (bindingResult.hasErrors()) {
            model.addAttribute("isEdit", isEdit != null && isEdit);
            return "employees/form";
        }
        
        try {
            if (isEdit != null && isEdit) {
                employeeService.updateEmployee(employee.getId(), employee);
            } else {
                employeeService.saveEmployee(employee);
            }
            return "redirect:/employees?success=Employee saved successfully";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("isEdit", isEdit != null && isEdit);
            return "employees/form";
        }
    }
    
    /**
     * Delete employee
     */
    @PostMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        try {
            employeeService.deleteEmployee(id);
            return "redirect:/employees?success=Employee deleted successfully";
        } catch (IllegalArgumentException e) {
            return "redirect:/employees?error=" + e.getMessage();
        }
    }
    
    /**
     * Search employees
     */
    @GetMapping("/search")
    public String searchEmployees(@RequestParam String searchTerm, Model model) {
        List<Employee> employees = employeeService.searchEmployeesByName(searchTerm);
        model.addAttribute("employees", employees);
        model.addAttribute("searchTerm", searchTerm);
        model.addAttribute("totalEmployees", employees.size());
        return "employees/list";
    }
    
    /**
     * Filter employees by department
     */
    @GetMapping("/department/{department}")
    public String getEmployeesByDepartment(@PathVariable String department, Model model) {
        List<Employee> employees = employeeService.getEmployeesByDepartment(department);
        model.addAttribute("employees", employees);
        model.addAttribute("department", department);
        model.addAttribute("totalEmployees", employees.size());
        return "employees/list";
    }
    
    // ==================== REST API ENDPOINTS ====================
    
    /**
     * Get all employees (REST API)
     */
    @GetMapping("/api")
    @ResponseBody
    public ResponseEntity<List<Employee>> getAllEmployeesApi() {
        List<Employee> employees = employeeService.getActiveEmployees();
        return ResponseEntity.ok(employees);
    }
    
    /**
     * Get employee by ID (REST API)
     */
    @GetMapping("/api/{id}")
    @ResponseBody
    public ResponseEntity<Employee> getEmployeeByIdApi(@PathVariable Long id) {
        Optional<Employee> employee = employeeService.getEmployeeById(id);
        return employee.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * Create new employee (REST API)
     */
    @PostMapping("/api")
    @ResponseBody
    public ResponseEntity<?> createEmployeeApi(@Valid @RequestBody Employee employee, 
                                             BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest().body("Validation errors: " + bindingResult.getAllErrors());
        }
        
        try {
            Employee savedEmployee = employeeService.saveEmployee(employee);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedEmployee);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    /**
     * Update employee (REST API)
     */
    @PutMapping("/api/{id}")
    @ResponseBody
    public ResponseEntity<?> updateEmployeeApi(@PathVariable Long id, 
                                             @Valid @RequestBody Employee employeeDetails,
                                             BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest().body("Validation errors: " + bindingResult.getAllErrors());
        }
        
        try {
            Employee updatedEmployee = employeeService.updateEmployee(id, employeeDetails);
            return ResponseEntity.ok(updatedEmployee);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    /**
     * Delete employee (REST API)
     */
    @DeleteMapping("/api/{id}")
    @ResponseBody
    public ResponseEntity<String> deleteEmployeeApi(@PathVariable Long id) {
        try {
            employeeService.deleteEmployee(id);
            return ResponseEntity.ok("Employee deleted successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    /**
     * Search employees (REST API)
     */
    @GetMapping("/api/search")
    @ResponseBody
    public ResponseEntity<List<Employee>> searchEmployeesApi(@RequestParam String name) {
        List<Employee> employees = employeeService.searchEmployeesByName(name);
        return ResponseEntity.ok(employees);
    }
    
    /**
     * Get employees by department (REST API)
     */
    @GetMapping("/api/department/{department}")
    @ResponseBody
    public ResponseEntity<List<Employee>> getEmployeesByDepartmentApi(@PathVariable String department) {
        List<Employee> employees = employeeService.getEmployeesByDepartment(department);
        return ResponseEntity.ok(employees);
    }
    
    /**
     * Get employees by salary range (REST API)
     */
    @GetMapping("/api/salary-range")
    @ResponseBody
    public ResponseEntity<List<Employee>> getEmployeesBySalaryRangeApi(
            @RequestParam Double minSalary, 
            @RequestParam Double maxSalary) {
        List<Employee> employees = employeeService.getEmployeesBySalaryRange(minSalary, maxSalary);
        return ResponseEntity.ok(employees);
    }
}

