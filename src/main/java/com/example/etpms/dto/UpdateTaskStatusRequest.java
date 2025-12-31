package com.example.etpms.dto;

import com.example.etpms.entity.TaskStatus;
import lombok.Data;

@Data
public class UpdateTaskStatusRequest {
    private TaskStatus status;
    private String remarks;
}
