package com.example.recipeBook.controllers;

import com.example.recipeBook.models.User;
import com.example.recipeBook.services.UserServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")
public class AuthController {
    private UserServices services;

    @Autowired
    public AuthController(UserServices services) {
        this.services = services;
    }

    public String authOptions() {
        return "";
    }

    @GetMapping("/register")
    public String registerForm() {
        return "auth/register";
    }

    @PostMapping
    public void register(@Valid User user) {

    }
}
