package com.example.recipeBook.controllers;

import com.example.recipeBook.models.User;
import com.example.recipeBook.services.UserServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/auth")
public class AuthController {
    private UserServices services;

    @Autowired
    public AuthController(UserServices services) {
        this.services = services;
    }

    @GetMapping("/options")
    public String authOptions() {
        return "auth/options";
    }

    @GetMapping("/register")
    public String registerForm() {
        return "auth/register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute("user") @Valid User user, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "auth/register";
        } else {
            services.save(user);
        }
        return "redirect:/auth/options";
    }

    @GetMapping("/login")
    public String loginForm() {
        return "auth/login";
    }

    @PostMapping("/login")
    public String login(@ModelAttribute("user") @Valid User user, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "auth/login";
        } else {
            Optional<User> foundUser = services.findByEmailAndPassword(user.getEmail(), user.getPassword());
            if (foundUser.isPresent()) {

            }
        }
        return "redirect:/auth/options";
    }

}
