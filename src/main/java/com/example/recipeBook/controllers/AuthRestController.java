package com.example.recipeBook.controllers;

import com.example.recipeBook.models.User;
import com.example.recipeBook.services.UserServices;
import com.fasterxml.jackson.datatype.jdk8.OptionalIntDeserializer;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthRestController {
    private UserServices services;

    @Autowired
    public AuthRestController(UserServices services) {
        this.services = services;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody @Valid User user) {
       services.save(user);
       return ResponseEntity.ok("Пользователь зарегистирован!");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody @Valid User user, HttpSession httpSession) {
        Optional<User> foundUser = services.findByEmailAndPassword(user.getEmail(), user.getPassword());
        if (foundUser.isPresent()) {
            httpSession.setAttribute("currentUser", foundUser.get());
            return ResponseEntity.ok("Вход выполнен");
        } else {
            return ResponseEntity.badRequest().body("Неверный email или пароль");
        }
    }
}
