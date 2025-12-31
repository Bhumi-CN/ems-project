package com.example.etpms.service;

import com.example.etpms.dto.TaskResponse;
import com.example.etpms.dto.UpdateTaskStatusRequest;
import com.example.etpms.entity.TaskAssignment;
import com.example.etpms.entity.User;
import com.example.etpms.repository.TaskAssignmentRepository;
import com.example.etpms.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeTaskService {

    private final TaskAssignmentRepository assignmentRepository;
    private final UserRepository userRepository;

    public EmployeeTaskService(TaskAssignmentRepository assignmentRepository,
                               UserRepository userRepository) {
        this.assignmentRepository = assignmentRepository;
        this.userRepository = userRepository;
    }

    // ===============================
    // VIEW MY TASKS (JWT BASED)
    // ===============================
    public List<TaskResponse> getMyTasksForLoggedInEmployee() {

        // 1️⃣ Get logged-in user email from JWT
        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        // 2️⃣ Fetch employee
        User employee = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        // 3️⃣ Fetch assignments
        List<TaskAssignment> assignments =
                assignmentRepository.findByEmployee(employee);

        // 4️⃣ Map to response
        return assignments.stream()
                .map(a -> new TaskResponse(
                        a.getTask().getId(),
                        a.getTask().getTitle(),
                        a.getTask().getDescription(),
                        a.getTask().getPriority(),
                        a.getStatus(),
                        a.getRemarks(),
                        employee.getEmail(),
                        a.getTask().getStartDate(),
                        a.getTask().getDueDate()
                ))
                .toList();
    }

    // ===============================
    // UPDATE TASK STATUS + REMARKS
    // ===============================
    public void updateTaskStatus(Long assignmentId,
                                 UpdateTaskStatusRequest request) {

        TaskAssignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new RuntimeException("Task assignment not found"));

        assignment.setStatus(request.getStatus());
        assignment.setRemarks(request.getRemarks());

        assignmentRepository.save(assignment);
    }
}
