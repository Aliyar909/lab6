package com.example.lab666.rest;

import com.example.lab666.entities.ApplicationRequest;
import com.example.lab666.services.ApplicationRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/requests")
public class ApplicationRequestRestController {

    private final ApplicationRequestService service;

    @GetMapping
    public List<ApplicationRequest> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApplicationRequest> getById(@PathVariable Long id) {
        ApplicationRequest req = service.getById(id);
        return req == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(req);
    }

    @PostMapping
    public ResponseEntity<ApplicationRequest> add(
            @RequestBody ApplicationRequest req,
            @RequestParam(value = "courseId", required = false) Long courseId,
            @RequestParam(value = "operatorIds", required = false) List<Long> operatorIds
    ) {
        ApplicationRequest saved = service.create(req, courseId, operatorIds);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApplicationRequest> update(
            @PathVariable Long id,
            @RequestBody ApplicationRequest req,
            @RequestParam(value = "courseId", required = false) Long courseId,
            @RequestParam(value = "operatorIds", required = false) List<Long> operatorIds
    ) {
        req.setId(id);
        ApplicationRequest saved = service.create(req, courseId, operatorIds);
        return ResponseEntity.ok(saved);
    }

    @PatchMapping("/{id}/toggle")
    public ResponseEntity<ApplicationRequest> toggle(@PathVariable Long id) {
        ApplicationRequest saved = service.toggleHandled(id);
        return saved == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(saved);
    }
}
