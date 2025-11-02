package com.example.lab666.repositories;

import com.example.lab666.entities.ApplicationRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationRequestRepository extends JpaRepository<ApplicationRequest, Long> {
    List<ApplicationRequest> findByFullNameIgnoreCaseContainingOrPhoneIgnoreCaseContainingOrCommentIgnoreCaseContaining(
            String fullName, String phone, String comment
    );

    List<ApplicationRequest> findAllByOrderByCreatedAtDesc();
}
