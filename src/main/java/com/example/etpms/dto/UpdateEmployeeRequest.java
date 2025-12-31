package com.example.etpms.dto;

import lombok.Data;

@Data
public class UpdateEmployeeRequest {
    private String email;     // optional
    private String password;  // optional
}
