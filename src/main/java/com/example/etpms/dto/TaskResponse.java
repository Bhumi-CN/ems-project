package com.example.etpms.dto;

import com.example.etpms.entity.TaskStatus;
import java.time.LocalDate;

public class TaskResponse {

    public Long taskId;
    public String title;
    public String description;
    public String priority;

    public TaskStatus status;
    public String remarks;

    public String employeeEmail;

    public LocalDate startDate;
    public LocalDate dueDate;

    public TaskResponse(
            Long taskId,
            String title,
            String description,
            String priority,
            TaskStatus status,
            String remarks,
            String employeeEmail,
            LocalDate startDate,
            LocalDate dueDate
    ) {
        this.taskId = taskId;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.remarks = remarks;
        this.employeeEmail = employeeEmail;
        this.startDate = startDate;
        this.dueDate = dueDate;
    }
}
