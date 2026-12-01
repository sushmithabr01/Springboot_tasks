package com.example.demo1.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping 
public class CollegeController {
    @GetMapping ("/college")
    public String college(){
        return "VIT";
    }

    @GetMapping ("/department")
    public String department(){
        return "S&H";
    }

    @GetMapping ("/course")
    public String course(){
        return "CSE-AI";
    }
}
