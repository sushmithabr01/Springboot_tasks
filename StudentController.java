package com.example.demo1.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class StudentController {
    @GetMapping ("/student")
    public String student(){
        return "studentId: 101, name: smitha, department: CSE-AI";
    }
    
    @GetMapping ("/student/name")
    public String name(){
        return "smitha";
    }

    @GetMapping ("/student/department")
    public String department(){
        return "CSE-AI";
    }
}
