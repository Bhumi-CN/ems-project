package com.example.etpms.service;

import com.example.etpms.dto.CreateEmployeeRequest;
import com.example.etpms.dto.EmployeeResponse;
import com.example.etpms.dto.UpdateEmployeeRequest;
import com.example.etpms.entity.Role;
import com.example.etpms.entity.User;
import com.example.etpms.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder;

    public AdminService(UserRepository userRepository,
                        BCryptPasswordEncoder encoder) {
        this.userRepository = userRepository;
        this.encoder = encoder;
    }

    // CREATE EMPLOYEE / MANAGER
    public EmployeeResponse createEmployee(CreateEmployeeRequest req) {

        if (userRepository.existsByEmail(req.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setEmail(req.getEmail());
        user.setPassword(encoder.encode(req.getPassword()));
        user.setRole(req.getRole());
        user.setActive(true);

        return mapToResponse(userRepository.save(user));
    }

    // LIST ALL USERS
    public List<EmployeeResponse> getAllEmployees() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // ACTIVATE / DEACTIVATE USER
    public EmployeeResponse changeStatus(Long id, boolean active) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setActive(active);
        return mapToResponse(userRepository.save(user));
    }

    // CHANGE ROLE
    public EmployeeResponse changeRole(Long id, String role) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setRole(Role.valueOf(role));
        return mapToResponse(userRepository.save(user));
    }

    // UPDATE EMPLOYEE DETAILS (EMAIL / PASSWORD)
    public EmployeeResponse updateEmployee(Long id, UpdateEmployeeRequest req) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Update email
        if (req.getEmail() != null && !req.getEmail().isBlank()) {

            if (!user.getEmail().equals(req.getEmail())
                    && userRepository.existsByEmail(req.getEmail())) {
                throw new RuntimeException("Email already exists");
            }

            user.setEmail(req.getEmail());
        }

        // Update password
        if (req.getPassword() != null && !req.getPassword().isBlank()) {
            user.setPassword(encoder.encode(req.getPassword()));
        }

        return mapToResponse(userRepository.save(user));
    }

    private EmployeeResponse mapToResponse(User user) {
        return new EmployeeResponse(
                user.getId(),
                user.getEmail(),
                user.getRole(),
                user.isActive()
        );
    }
}
