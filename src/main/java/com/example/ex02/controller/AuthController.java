package com.example.ex02.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/auth/login")
public class AuthController {
    @GetMapping("/login")
    public String login() {
        return "API public hoat dong";
    }
}
