package com.example.lab666.services;

import com.example.lab666.entities.ApplicationRequest;
import com.example.lab666.entities.Operators;
import com.example.lab666.repositories.ApplicationRequestRepository;
import com.example.lab666.repositories.OperatorsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OperatorsService {

    private final OperatorsRepository operatorsRepository;
    private final ApplicationRequestRepository requestRepository;

    public ApplicationRequest assignOperatorsToRequest(List<Long> operatorIds, Long requestId) {
        ApplicationRequest req = requestRepository.findById(requestId).orElse(null);
        if (req == null) return null;

        Set<Operators> ops = operatorIds == null ? Set.of() :
                operatorIds.stream()
                        .map(operatorsRepository::findById)
                        .filter(java.util.Optional::isPresent)
                        .map(java.util.Optional::get)
                        .collect(Collectors.toSet());

        req.getOperators().addAll(ops);

        ops.forEach(op -> op.getRequests().add(req));

        return requestRepository.save(req);
    }
}
