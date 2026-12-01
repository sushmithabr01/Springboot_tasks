package com.example.demo1.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class WelcomeController {
    @GetMapping ("/welcome")
    public String welcome(){
        return "Welcome SpringBoot Development";
    }

    @GetMapping ("/about")
    public String about(){
        return "My name is smitha. i am currently pursuing btech 3rd year.";
    }
}
