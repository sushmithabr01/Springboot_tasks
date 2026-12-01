package com.example.demo1.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/movies")
public class MovieController {

    @GetMapping
    public String getAllMovies() {
        return "Displaying all movies";
    }

    @GetMapping("/{id}")
    public String getMovieById(@PathVariable int id) {
        return "Movie ID: " + id;
    }

    @GetMapping("/genre")
    public String getMoviesByGenre(@RequestParam String genre) {
        return "Movies Genre: " + genre;
    }

    @PostMapping
    public String addMovie(@RequestBody String movie) {
        return "Movie added successfully: " + movie;
    }

    @PutMapping("/{id}")
    public String updateMovie(@PathVariable int id,
                              @RequestBody String movie) {
        return "Movie ID " + id + " updated successfully: " + movie;
    }

    @DeleteMapping("/{id}")
    public String deleteMovie(@PathVariable int id) {
        return "Movie ID " + id + " deleted successfully";
    }
}

