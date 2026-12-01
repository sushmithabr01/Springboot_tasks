package com.example.demo1.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController 
public class EmployeeController {
    @GetMapping ("/employee/{id}")
    public String employee(@PathVariable int id){
    return "Employee ID: " + id;
    }

    @GetMapping ("/employee/department")
    public String department(@RequestParam String department){
        return "Department Name:" + department;
    }
}
