package com.example.etpms.repository;

import java.util.List;
import java.util.Optional;

import com.example.etpms.entity.Role;
import com.example.etpms.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    List<User> findByRole(Role role);
}
