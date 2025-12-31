
package com.example.etpms.controller;
import com.example.etpms.dto.*;
import com.example.etpms.service.AuthService;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/auth")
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
public class AuthController {
 private final AuthService service;
 public AuthController(AuthService service){ this.service=service; }
 @PostMapping("/register")
 public AuthResponse register(@RequestBody RegisterRequest r){ return service.register(r); }
 @PostMapping("/login")
 public AuthResponse login(@RequestBody LoginRequest r){ return service.login(r); }
}
