package com.example.lab666.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "operators")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Operators {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String department;

    @Builder.Default
    @ManyToMany(mappedBy = "operators")
    private Set<ApplicationRequest> requests = new HashSet<>();
}
