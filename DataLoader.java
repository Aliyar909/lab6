package com.example.lab666.config;

import com.example.lab666.entities.Courses;
import com.example.lab666.entities.Operators;
import com.example.lab666.repositories.CoursesRepository;
import com.example.lab666.repositories.OperatorsRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(CoursesRepository coursesRepo, OperatorsRepository opRepo) {
        return args -> {
            if (coursesRepo.count() == 0) {
                coursesRepo.save(new Courses(null, "Java Base", "Основы Java", 70000));
                coursesRepo.save(new Courses(null, "Spring Boot", "Создание CRUD веб-приложения", 90000));
                coursesRepo.save(new Courses(null, "Database & SQL", "Работа с PostgreSQL", 60000));
            }

            if (opRepo.count() == 0) {
                opRepo.save(new Operators(null, "David", "Beckham", "IT", null));
                opRepo.save(new Operators(null, "Kairat ", "Nurtas", "Marketing", null));
                opRepo.save(new Operators(null, "Toni", "Kroos", "Sales", null));
            }
        };
    }
}
