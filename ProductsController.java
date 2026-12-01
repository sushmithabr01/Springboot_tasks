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
@RequestMapping("/products")
public class ProductsController {

    @GetMapping
    public String getAllProducts() {
        return "Displaying all products";
    }

    @GetMapping("/{id}")
    public String getProductById(@PathVariable int id) {
        return "Product ID: " + id;
    }

    @PostMapping
    public String addProduct(@RequestBody String product) {
        return "Product added successfully: " + product;
    }

    @PutMapping("/{id}")
    public String updateProduct(@PathVariable int id,
                                @RequestBody String product) {
        return "Product ID " + id + " updated successfully: " + product;
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id) {
        return "Product ID " + id + " deleted successfully";
    }
}
