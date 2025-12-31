package com.example.etpms.dto;

import com.example.etpms.entity.Role;
import lombok.Data;

@Data
public class CreateEmployeeRequest {
    private String email;
    private String password;
    private Role role;   // EMPLOYEE or MANAGER
}
