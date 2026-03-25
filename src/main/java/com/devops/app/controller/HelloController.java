package com.devops.app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "DevOps App is running 🚀";
    }

    @GetMapping("/api/users")
    public String users() {
        return "Users API working";
    }
}