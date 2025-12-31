
package com.example.etpms.service;
import com.example.etpms.dto.*;
import com.example.etpms.entity.User;
import com.example.etpms.repository.UserRepository;
import com.example.etpms.util.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
@Service
public class AuthService {
 private final UserRepository repo;
 private final JwtUtil jwt;
 private final BCryptPasswordEncoder encoder;
 public AuthService(UserRepository repo, JwtUtil jwt, BCryptPasswordEncoder encoder){
  this.repo=repo; this.jwt=jwt; this.encoder=encoder;
 }
 public AuthResponse register(RegisterRequest req){
  if(repo.existsByEmail(req.getEmail())) throw new RuntimeException("Email already exists");
  User u=new User();
  u.setEmail(req.getEmail());
  u.setPassword(encoder.encode(req.getPassword()));
  u.setRole(req.getRole());
  repo.save(u);
  return new AuthResponse(jwt.generateToken(u.getEmail(),u.getRole().name()),u.getRole().name());
 }
 public AuthResponse login(LoginRequest req){
  User u=repo.findByEmail(req.getEmail()).orElseThrow(()->new RuntimeException("User not found"));
  if(!encoder.matches(req.getPassword(),u.getPassword())) throw new RuntimeException("Invalid password");
  return new AuthResponse(jwt.generateToken(u.getEmail(),u.getRole().name()),u.getRole().name());
 }
}
