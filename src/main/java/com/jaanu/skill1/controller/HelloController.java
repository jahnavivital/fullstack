package com.example.skill1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Welcome to Skill-1 Spring Boot Application!";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello Jahnavi 👋";
    }
}