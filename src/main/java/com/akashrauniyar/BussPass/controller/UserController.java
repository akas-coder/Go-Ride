package com.akashrauniyar.BussPass.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.akashrauniyar.BussPass.model.User;
import com.akashrauniyar.BussPass.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {

    @Autowired
    private UserService userService;
    //home page
    @GetMapping("/")
    public String home() {
        return "index"; // loads index.html
    }

     //Show registration form
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new User());
        return "register"; // Thymeleaf: register.html
    }

    // Handle registration form submission
    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user, Model model) {
        userService.registerUser(user);
        model.addAttribute("message", "Registration successful! Please login.");
        return "login"; // redirect to login page
    }

    // Show login form
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("user", new User());
        return "login";

    }

    // Handle login submission
    @PostMapping("/login")
    public String loginUser(@ModelAttribute User user, HttpSession session, Model model) {
        User validUser = userService.login(user.getEmail(), user.getPassword());
        if (validUser != null) {
            session.setAttribute("loggedInUser", validUser);
            if ("ADMIN".equalsIgnoreCase(validUser.getRole())) {
                return "redirect:/admin/dashboard";
            } else {
                return "redirect:/user/dashboard";
            }
        } else {
            model.addAttribute("error", "Invalid email or password");
            return "login";
        }
    }

    // User dashboard
    @GetMapping("/user/dashboard")
    public String userDashboard() {
        return "user_dashboard"; // Thymeleaf: user_dashboard.html
    }

    // Admin dashboard
    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        return "admin_dashboard"; // Thymeleaf: admin_dashboard.html
    }

    // Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}

