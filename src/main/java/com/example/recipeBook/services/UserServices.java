package com.example.recipeBook.services;

import com.example.recipeBook.models.Recipe;
import com.example.recipeBook.models.User;
import com.example.recipeBook.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServices {
    private UserRepository repository;

    @Autowired
    public UserServices(UserRepository repository) {
        this.repository = repository;
    }

    public User save(User user) {
        return repository.save(user);
    }

    public User findById(long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Пользователь не найден"));
    }

    public void deleteById(long id) {
        repository.findById(id);
    }

    public Optional<User> findByEmailAndPassword(String email, String passowrd) {
        return repository.findByEmailAndPassword(email, passowrd);
    }
}
