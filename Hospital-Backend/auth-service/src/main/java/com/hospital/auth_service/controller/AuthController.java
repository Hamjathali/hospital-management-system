package com.hospital.auth_service.controller;

import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

import com.hospital.auth_service.entity.User;
import com.hospital.auth_service.service.AuthService;
import com.hospital.auth_service.config.JwtUtil;
import com.hospital.auth_service.dto.LoginResponse;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/auth")
// @CrossOrigin(origins = "*")
@RequiredArgsConstructor

public class AuthController {

    private final AuthService service;
    private final JwtUtil jwtUtil;

    // REGISTER
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.register(user);
    }


    @PostMapping("/login")
    public LoginResponse login(@RequestBody User user) {

        User dbUser = service.login(user.getUsername(), user.getPassword());

        String token = jwtUtil.generateToken(
            dbUser.getUsername(),
            dbUser.getRole(),
            dbUser.getPatientId()
            
        );

        // ✅ return DTO instead of String
        return new LoginResponse(
            token,
            dbUser.getUsername(),
            dbUser.getRole()
        );
    }

    // GET ALL USERS (optional admin use)
    @GetMapping
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }

    //  GET USER BY ID
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return service.getUserById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        return service.updateUser(id, user);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        return service.deleteUser(id);
    }
}



