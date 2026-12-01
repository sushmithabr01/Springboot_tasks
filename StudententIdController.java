package com.example.demo1.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class StudententIdController {
    @GetMapping ("/student/{id}")
    public String student(@PathVariable int id ){
        return ("Student ID:" + id);
    }
}
