package com.example.etpms.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
@Data
@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String priority; // HIGH, MEDIUM, LOW

    private LocalDate startDate;
    private LocalDate dueDate;

    // getters & setters
}
