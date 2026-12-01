package com.example.demo1.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class ProductController {
    @GetMapping ("/product/search")
    public String search(@RequestParam String name){
        return"Product Name:" + name;
    }
}
