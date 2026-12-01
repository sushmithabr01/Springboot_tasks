package com.example.demo1.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/employees")
public class EmployeesController {

    @GetMapping
    public String getAllEmployees() {
        return "Displaying all employees";
    }

    @GetMapping("/{id}")
    public String getEmployeeById(@PathVariable int id) {
        return "Employee ID: " + id;
    }

    @PostMapping
    public String addEmployee(@RequestBody String employee) {
        return "Employee added successfully: " + employee;
    }

    @PutMapping("/{id}")
    public String updateSalary(@PathVariable int id,
                               @RequestBody String salary) {
        return "Salary updated successfully for Employee ID: " + id
                + ". New Salary: " + salary;
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {
        return "Employee ID " + id + " deleted successfully";
    }
}

