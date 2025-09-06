package com.employment.controller;

import com.employment.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Home controller for the application
 * 
 * This class demonstrates:
 * - Basic controller mapping
 * - Model data preparation
 * - Dashboard functionality
 */
@Controller
public class HomeController {
    
    private final EmployeeService employeeService;
    
    @Autowired
    public HomeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    
    /**
     * Home page with dashboard
     */
    @GetMapping("/")
    public String home(Model model) {
        // Get statistics for dashboard
        long totalEmployees = employeeService.getAllEmployees().size();
        long activeEmployees = employeeService.getActiveEmployees().size();
        
        // Get department counts
        long engineeringCount = employeeService.getEmployeeCountByDepartment("Engineering");
        long hrCount = employeeService.getEmployeeCountByDepartment("HR");
        long financeCount = employeeService.getEmployeeCountByDepartment("Finance");
        long marketingCount = employeeService.getEmployeeCountByDepartment("Marketing");
        
        // Get recent employees (last 5)
        var recentEmployees = employeeService.getActiveEmployees().stream()
                .sorted((e1, e2) -> e2.getHireDate().compareTo(e1.getHireDate()))
                .limit(5)
                .toList();
        
        model.addAttribute("totalEmployees", totalEmployees);
        model.addAttribute("activeEmployees", activeEmployees);
        model.addAttribute("inactiveEmployees", totalEmployees - activeEmployees);
        model.addAttribute("engineeringCount", engineeringCount);
        model.addAttribute("hrCount", hrCount);
        model.addAttribute("financeCount", financeCount);
        model.addAttribute("marketingCount", marketingCount);
        model.addAttribute("recentEmployees", recentEmployees);
        
        return "home";
    }
}

