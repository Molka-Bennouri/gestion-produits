package com.gestion.produits.controller;

import com.gestion.produits.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ConnexionController {

    @Autowired
    private AdminService adminService;

    // Display login page
    @GetMapping("/connexion")
    public String showLoginPage() {
        return "login"; // login.html
    }

    // Handle form submission
    @PostMapping("/connexion")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        Model model) {

        boolean success = adminService.authenticate(email, password);

        if (success) {
            return "redirect:/products";
        } else {
            model.addAttribute("error", "Connexion failed");
            return "login";
        }
    }
}
