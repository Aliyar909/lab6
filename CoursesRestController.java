package com.example.lab666.rest;

import com.example.lab666.entities.Courses;
import com.example.lab666.services.CoursesService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CoursesRestController {

    private final CoursesService service;

    @GetMapping
    public List<Courses> getAllCourses() {
        return service.getAllCourses();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Courses> getById(@PathVariable Long id) {
        Courses c = service.getById(id);
        return (c == null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(c);
    }

    @PostMapping
    public ResponseEntity<Courses> addCourse(@RequestBody Courses course) {
        Courses saved = service.addCourse(course);
        return ResponseEntity.created(URI.create("/api/courses/" + saved.getId())).body(saved);
    }
}
