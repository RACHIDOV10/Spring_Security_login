package com.example.SpringSecurityAdv.controllers;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/login")
    public String login() {
        return "login"; // login.html dans src/main/resources/templates
    }

    @GetMapping("/home")
    public String home() {
        return "home"; // home.html
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        return "admin-dashboard"; // admin-dashboard.html
    }

    @GetMapping("/user/dashboard")
    public String userDashboard() {
        return "user-dashboard"; // user-dashboard.html
    }
}
