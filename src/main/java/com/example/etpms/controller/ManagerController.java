package com.example.etpms.controller;

import com.example.etpms.dto.CreateTaskRequest;
import com.example.etpms.dto.TaskResponse;
import com.example.etpms.dto.UpdateTaskRequest;
import com.example.etpms.entity.User;
import com.example.etpms.service.ManagerTaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/manager/tasks")
@CrossOrigin(
        origins = "*",
        allowedHeaders = "*",
        methods = {
                RequestMethod.GET,
                RequestMethod.POST,
                RequestMethod.PUT,
                RequestMethod.DELETE,
                RequestMethod.OPTIONS
        }
)
public class ManagerController {

    private final ManagerTaskService service;


    public ManagerController(ManagerTaskService service) {
        this.service = service;
    }

    // ===============================
    // CREATE TASK
    // POST /api/manager/tasks
    // ===============================
    @PostMapping
    public void createTask(@RequestBody CreateTaskRequest request) {
        service.createTask(request);
    }

    // ===============================
    // UPDATE TASK
    // PUT /api/manager/tasks/{taskId}
    // ===============================
    @PutMapping("/{taskId}")
    public void updateTask(@PathVariable Long taskId,
                           @RequestBody UpdateTaskRequest request) {
        service.updateTask(taskId, request);
    }

    // ===============================
    // GET ALL TASKS
    // GET /api/manager/tasks
    // ===============================
    @GetMapping
    public List<TaskResponse> getAllTasks() {
        return service.getAllTasks();
    }

    // ===============================
    // GET TASK PROGRESS
    // GET /api/manager/tasks/{taskId}/progress
    // ===============================
    @GetMapping("/{taskId}/progress")
    public List<TaskResponse> viewProgress(@PathVariable Long taskId) {
        return service.viewTaskProgress(taskId);
    }

    // ===============================
    // GET TASKS BY EMPLOYEE
    // GET /api/manager/tasks/employee/{employeeId}
    // ===============================
    @GetMapping("/employee/{employeeId}")
    public List<TaskResponse> getTasksByEmployee(@PathVariable Long employeeId) {
        return service.getTasksByEmployee(employeeId);
    }
    // ===============================
// GET MANAGER TEAM (EMPLOYEES)
// GET /api/manager/tasks/employees
// ===============================
    @GetMapping("/employees")
    public List<User> getMyTeam() {
        return service.getMyTeam();
    }

}
