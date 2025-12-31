package com.example.etpms.service;

import com.example.etpms.dto.CreateTaskRequest;
import com.example.etpms.dto.TaskResponse;
import com.example.etpms.dto.UpdateTaskRequest;
import com.example.etpms.entity.*;
import com.example.etpms.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ManagerTaskService {

    private final TaskRepository taskRepo;
    private final TaskAssignmentRepository assignRepo;
    private final UserRepository userRepo;

    public ManagerTaskService(TaskRepository taskRepo,
                              TaskAssignmentRepository assignRepo,
                              UserRepository userRepo) {
        this.taskRepo = taskRepo;
        this.assignRepo = assignRepo;
        this.userRepo = userRepo;
    }

    // ===============================
    // CREATE + ASSIGN TASK
    // ===============================
    public void createTask(CreateTaskRequest request) {

        Task task = new Task();
        task.setTitle(request.title);
        task.setDescription(request.description);
        task.setPriority(request.priority);
        task.setStartDate(request.startDate);
        task.setDueDate(request.dueDate);

        taskRepo.save(task);

        for (Long empId : request.employeeIds) {
            User emp = userRepo.findById(empId)
                    .orElseThrow(() -> new RuntimeException("Employee not found"));

            TaskAssignment ta = new TaskAssignment();
            ta.setTask(task);
            ta.setEmployee(emp);
            ta.setStatus(TaskStatus.PENDING);

            assignRepo.save(ta);
        }
    }

    // ===============================
    // UPDATE TASK
    // ===============================
    public void updateTask(Long taskId, UpdateTaskRequest request) {

        Task task = taskRepo.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setTitle(request.title);
        task.setDescription(request.description);
        task.setPriority(request.priority);
        task.setStartDate(request.startDate);
        task.setDueDate(request.dueDate);

        taskRepo.save(task);
    }

    // ===============================
    // GET ALL TASKS (Manager View)
    // ===============================
    public List<TaskResponse> getAllTasks() {
        return taskRepo.findAll()
                .stream()
                .map(t -> new TaskResponse(
                        t.getId(),
                        t.getTitle(),
                        t.getDescription(),
                        t.getPriority(),
                        null,
                        null,
                        null,
                        t.getStartDate(),
                        t.getDueDate()
                ))
                .collect(Collectors.toList());
    }

    // ===============================
    // VIEW TASK PROGRESS
    // ===============================
    public List<TaskResponse> viewTaskProgress(Long taskId) {

        return assignRepo.findByTaskId(taskId)
                .stream()
                .map(a -> new TaskResponse(
                        a.getTask().getId(),
                        a.getTask().getTitle(),
                        a.getTask().getDescription(),
                        a.getTask().getPriority(),
                        a.getStatus(),
                        a.getRemarks(),
                        a.getEmployee().getEmail(),
                        a.getTask().getStartDate(),
                        a.getTask().getDueDate()
                ))
                .collect(Collectors.toList());
    }

    // ===============================
    // GET MANAGER TEAM (EMPLOYEES)
    // ===============================
    public List<User> getMyTeam() {
        return userRepo.findByRole(Role.EMPLOYEE);
    }

    // ===============================
    // GET TASKS BY EMPLOYEE
    // ===============================
    public List<TaskResponse> getTasksByEmployee(Long employeeId) {

        User emp = userRepo.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        return assignRepo.findByEmployee(emp)
                .stream()
                .map(a -> new TaskResponse(
                        a.getTask().getId(),
                        a.getTask().getTitle(),
                        a.getTask().getDescription(),
                        a.getTask().getPriority(),
                        a.getStatus(),
                        a.getRemarks(),
                        emp.getEmail(),
                        a.getTask().getStartDate(),
                        a.getTask().getDueDate()
                ))
                .collect(Collectors.toList());
    }
}
