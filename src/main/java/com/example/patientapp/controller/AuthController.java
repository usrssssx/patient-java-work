package com.example.patientapp.controller;

import com.example.patientapp.model.User;
import com.example.patientapp.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        // Default role for new users. Admin can be added manually or via specific logic.
        // For this task, maybe I'll allow selecting role or just default to USER.
        // User asked for ADMIN and USER. Let's make the first user or just check a checkbox?
        // Simple approach: Default to USER. To make an ADMIN, modify DB or add logic.
        // Or, allow selecting in form. I'll add a simple selection in the form for demonstration.
        // Actually, to make it safe, usually registration is just USER.
        // I'll make it so if the username contains "admin", they get admin role (for easy testing),
        // or just rely on the form passing the role if I add a field.
        // Let's add a dropdown in the registration form.
        
        // Ensure role has ROLE_ prefix
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("ROLE_USER");
        } else if (!user.getRole().startsWith("ROLE_")) {
            user.setRole("ROLE_" + user.getRole());
        }
        
        userRepository.save(user);
        return "redirect:/login";
    }
}
