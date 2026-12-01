package com.example.demo1.Controller;

import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping ("/students")
public class ManagementController {
    @GetMapping
    public String getAllStudents() {
        return "Displaying all students";
    }

    @GetMapping("/{id}")
    public String getStudent(@PathVariable int id) {
        return "Student ID: " + id;
    }

    @PostMapping
    public String addStudent(@RequestBody Map<String, Object> student) {
        return "Student added successfully: " + student;
    }

    @PutMapping("/{id}")
    public String updateStudent(
            @PathVariable int id,
            @RequestBody Map<String, Object> student) {

        return "Student ID " + id + " updated successfully: " + student;
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        return "Student ID " + id + " deleted successfully";
    }
    
}
