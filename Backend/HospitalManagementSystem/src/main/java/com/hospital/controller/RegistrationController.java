package com.hospital.controller;

import org.springframework.web.bind.annotation.*;
import com.hospital.model.User;
import com.hospital.service.UserService;

@RestController
@RequestMapping("/api/register")
@CrossOrigin(origins = "http://localhost:5173")
public class RegistrationController {

    private final UserService service;

    public RegistrationController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public User register(@RequestBody User user) {
        return service.register(user);
    }
}
