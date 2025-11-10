package com.ead2.ems_backend.controller;

import com.ead2.ems_backend.entity.Admin;
import com.ead2.ems_backend.repo.AdminRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admins")
@RequiredArgsConstructor
public class AdminController {

    private final AdminRepo adminRepo;
    private final PasswordEncoder passwordEncoder;

    // Create new admin
    @PostMapping("/register")
    public ResponseEntity<String> registerAdmin(@RequestBody Admin admin) {
        if (adminRepo.findByUsername(admin.getUsername()).isPresent()) {
            return new ResponseEntity<>("Username already exists!", HttpStatus.BAD_REQUEST);
        }

        admin.setPassword(passwordEncoder.encode(admin.getPassword()));
        adminRepo.save(admin);
        return new ResponseEntity<>("Admin registered successfully!", HttpStatus.CREATED);
    }
}