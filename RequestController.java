package com.example.lab666.controllers;

import com.example.lab666.entities.ApplicationRequest;
import com.example.lab666.repositories.CoursesRepository;
import com.example.lab666.repositories.OperatorsRepository;
import com.example.lab666.services.ApplicationRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/requests")
public class RequestController {

    private final ApplicationRequestService appService;
    private final CoursesRepository coursesRepository;
    private final OperatorsRepository operatorsRepository;

    // список заявок + поиск
    @GetMapping
    public String list(@RequestParam(value = "q", required = false) String q, Model model) {
        List<ApplicationRequest> items = (q == null || q.isBlank())
                ? appService.getAll()
                : appService.search(q.trim());
        model.addAttribute("requests", items);
        return "requests";
    }

    // страница добавления
    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("courses", coursesRepository.findAll());
        model.addAttribute("operators", operatorsRepository.findAll());
        return "addRequest";
    }

    // сохранение формы
    @PostMapping
    public String create(@RequestParam String fullName,
                         @RequestParam String phone,
                         @RequestParam(required = false) String comment,
                         @RequestParam Long courseId,
                         @RequestParam(name = "operatorIds", required = false) List<Long> operatorIds) {

        appService.createWithRelations(fullName, phone, comment, courseId, operatorIds);
        return "redirect:/requests";
    }
}
