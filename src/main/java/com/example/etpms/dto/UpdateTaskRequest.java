package com.example.etpms.dto;

import java.time.LocalDate;

public class UpdateTaskRequest {

    public String title;
    public String description;
    public String priority;
    public LocalDate startDate;
    public LocalDate dueDate;
}
