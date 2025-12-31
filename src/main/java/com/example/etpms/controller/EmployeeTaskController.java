package com.example.etpms.controller;

import com.example.etpms.dto.TaskResponse;
import com.example.etpms.dto.UpdateTaskStatusRequest;
import com.example.etpms.service.EmployeeTaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee/tasks")
@CrossOrigin(origins = "*")
public class EmployeeTaskController {

    private final EmployeeTaskService service;

    public EmployeeTaskController(EmployeeTaskService service) {
        this.service = service;
    }

    // VIEW MY TASKS
    @GetMapping("/me")
    public List<TaskResponse> getMyTasks() {
        return service.getMyTasksForLoggedInEmployee();
    }

    // UPDATE TASK STATUS
    @PutMapping("/assignment/{assignmentId}")
    public void updateStatus(
            @PathVariable Long assignmentId,
            @RequestBody UpdateTaskStatusRequest request) {
        service.updateTaskStatus(assignmentId, request);
    }
}
