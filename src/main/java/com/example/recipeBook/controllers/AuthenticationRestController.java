/*package com.example.recipeBook.controllers;

import com.example.recipeBook.models.User;
import com.example.recipeBook.services.UserServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/Authentication")
public class AuthenticationRestController {
    private UserServices services;

    @Autowired
    public AuthenticationRestController(UserServices services) {
        this.services = services;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User register(@RequestBody @Valid User user) {
        return services.save(user);
    }

}*/
