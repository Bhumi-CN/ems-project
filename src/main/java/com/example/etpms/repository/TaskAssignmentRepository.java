package com.example.etpms.repository;

import com.example.etpms.entity.TaskAssignment;
import com.example.etpms.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskAssignmentRepository extends JpaRepository<TaskAssignment, Long> {

    // For: GET /api/manager/tasks/{taskId}/progress
    List<TaskAssignment> findByTaskId(Long taskId);

    // For: GET /api/manager/tasks/employee/{employeeId}
    List<TaskAssignment> findByEmployeeId(Long employeeId);

    List<TaskAssignment> findByEmployee(User employee);
}
