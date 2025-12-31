package com.example.etpms.dto;

import java.time.LocalDate;
import java.util.List;

public class CreateTaskRequest {

    public String title;
    public String description;
    public String priority;
    public LocalDate startDate;
    public LocalDate dueDate;

    public List<Long> employeeIds; // multiple employees
}
