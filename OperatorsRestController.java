package com.example.lab666.rest;

import com.example.lab666.entities.ApplicationRequest;
import com.example.lab666.services.OperatorsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/operators")
public class OperatorsRestController {

    private final OperatorsService operatorsService;

    @GetMapping
    public List<String> getAllOperators() {
        return List.of(); // пусто — потому что сущности операторов пока нет
    }


    @PostMapping
    public ResponseEntity<String> addOperator(@RequestBody(required = false) String ignored) {
        return ResponseEntity.ok("operator stub created");
    }


    @PostMapping("/{operatorId}/assign/{requestId}")
    public ResponseEntity<ApplicationRequest> assignOperator(@PathVariable Long operatorId,
                                                             @PathVariable Long requestId) {
        ApplicationRequest req =
                operatorsService.assignOperatorsToRequest(List.of(operatorId), requestId);
        return (req == null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(req);
    }
}
