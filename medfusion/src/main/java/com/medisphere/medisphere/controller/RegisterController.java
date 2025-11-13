package com.medisphere.medisphere.controller;

import com.medisphere.medisphere.model.User;
import com.medisphere.medisphere.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class RegisterController {

    @Autowired
    private UserRepository repo;

    // Show register page
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new User());
        return "register"; // maps to register.html
    }

    // Handle registration form submit
    @PostMapping("/register")
    public String processRegister(@ModelAttribute User user, Model model) {
        if (repo.findByUsername(user.getUsername()) != null) {
            model.addAttribute("error", "Username already exists!");
            return "register";
        }
        repo.save(user);
        model.addAttribute("success", "Registration successful! Please log in.");
        return "login"; // redirect to login page
    }
}
