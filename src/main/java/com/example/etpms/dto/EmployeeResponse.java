package com.example.etpms.dto;

import com.example.etpms.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmployeeResponse {
    private Long id;
    private String email;
    private Role role;
    private boolean active;
}
