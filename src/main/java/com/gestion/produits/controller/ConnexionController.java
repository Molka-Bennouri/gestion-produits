package com.gestion.produits.controller;

import org.springframework.stereotype.Controller;
import com.gestion.produits.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
public class ConnexionController {
    @Autowired
    private AdminService adminService;

    @GetMapping("/login")
    public String loginPage() {
        return "login"; // login.html dans src/main/resources/templates
    }

    @PostMapping("/connexion")
    public Map<String, Object> login(@RequestBody LoginRequest request) {
        boolean success = adminService.authenticate(
                request.getUsername(),
                request.getEmail(),
                request.getPassword()
        );

        Map<String, Object> response = new HashMap<>();
        if (success) {
            response.put("status", "success");
            response.put("message", "Login successful");
        } else {
            response.put("status", "failed");
            response.put("message", "Connexion failed");
        }
        return response;
    }

    public static class LoginRequest {
        private String username;
        private String email;
        private String password;

        // getters et setters
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}
