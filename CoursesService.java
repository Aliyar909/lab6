package com.example.lab666.services;

import com.example.lab666.entities.Courses;
import com.example.lab666.repositories.CoursesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CoursesService {
    private final CoursesRepository repository;

    public List<Courses> getAllCourses() {
        return repository.findAll();
    }

    public Courses getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Courses addCourse(Courses c) {
        return repository.save(c);
    }
}
