package com.example.etpms.controller;

import com.example.etpms.dto.CreateEmployeeRequest;
import com.example.etpms.dto.EmployeeResponse;
import com.example.etpms.dto.UpdateEmployeeRequest;
import com.example.etpms.service.AdminService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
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
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // CREATE EMPLOYEE / MANAGER
    @PostMapping("/employees")
    public EmployeeResponse createEmployee(
            @RequestBody CreateEmployeeRequest request) {
        return adminService.createEmployee(request);
    }

    // LIST ALL USERS
    @GetMapping("/employees")
    public List<EmployeeResponse> getAllEmployees() {
        return adminService.getAllEmployees();
    }

    // ACTIVATE / DEACTIVATE USER
    @PutMapping("/employees/{id}/status")
    public EmployeeResponse changeStatus(
            @PathVariable Long id,
            @RequestParam boolean active) {
        return adminService.changeStatus(id, active);
    }

    // CHANGE ROLE
    @PutMapping("/employees/{id}/role")
    public EmployeeResponse changeRole(
            @PathVariable Long id,
            @RequestParam String role) {
        return adminService.changeRole(id, role);
    }

    // UPDATE EMPLOYEE DETAILS
    @PutMapping("/employees/{id}")
    public EmployeeResponse updateEmployee(
            @PathVariable Long id,
            @RequestBody UpdateEmployeeRequest request) {
        return adminService.updateEmployee(id, request);
    }
}
