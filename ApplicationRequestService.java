package com.example.lab666.services;

import com.example.lab666.entities.ApplicationRequest;
import com.example.lab666.entities.Courses;
import com.example.lab666.entities.Operators;
import com.example.lab666.repositories.ApplicationRequestRepository;
import com.example.lab666.repositories.CoursesRepository;
import com.example.lab666.repositories.OperatorsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ApplicationRequestService {

    private final ApplicationRequestRepository requestRepository;
    private final CoursesRepository coursesRepository;
    private final OperatorsRepository operatorsRepository;

    public List<ApplicationRequest> getAll() {
        return requestRepository.findAllByOrderByCreatedAtDesc();
    }

    public List<ApplicationRequest> search(String query) {
        String needle = query.trim();
        return requestRepository
                .findByFullNameIgnoreCaseContainingOrPhoneIgnoreCaseContainingOrCommentIgnoreCaseContaining(
                        needle, needle, needle);
    }

    public void createWithRelations(String fullName,
                                    String phone,
                                    String comment,
                                    Long courseId,
                                    List<Long> operatorIds) {

        ApplicationRequest req = new ApplicationRequest();
        req.setFullName(fullName);
        req.setPhone(phone);
        req.setComment(comment);
        req.setHandled(false);
        req.setCreatedAt(LocalDateTime.now());

        if (courseId != null) {
            Courses course = coursesRepository.findById(courseId).orElse(null);
            req.setCourse(course); // теперь метод существует
        }

        if (operatorIds != null && !operatorIds.isEmpty()) {
            List<Operators> found = operatorsRepository.findAllById(operatorIds);
            Set<Operators> ops = new HashSet<>(found);
            req.setOperators(ops);
        }

        requestRepository.save(req);
    }

    public ApplicationRequest getById(Long id) {
        return requestRepository.findById(id).orElse(null);
    }

    public ApplicationRequest create(ApplicationRequest src, Long courseId, List<Long> operatorIds) {
        ApplicationRequest req = new ApplicationRequest();
        req.setFullName(src.getFullName());
        req.setPhone(src.getPhone());
        req.setComment(src.getComment());
        req.setHandled(false);
        req.setCreatedAt(LocalDateTime.now());

        if (courseId != null) {
            Courses course = coursesRepository.findById(courseId).orElse(null);
            req.setCourse(course);
        }
        if (operatorIds != null && !operatorIds.isEmpty()) {
            List<Operators> found = operatorsRepository.findAllById(operatorIds);
            req.setOperators(new HashSet<>(found));
        }
        return requestRepository.save(req);
    }

    public ApplicationRequest toggleHandled(Long id) {
        ApplicationRequest req = requestRepository.findById(id).orElse(null);
        if (req == null) return null;
        boolean current = Boolean.TRUE.equals(req.getHandled());
        req.setHandled(!current);
        return requestRepository.save(req);
    }
}
