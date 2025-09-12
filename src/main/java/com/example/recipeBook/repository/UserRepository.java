package com.example.recipeBook.repository;

import com.example.recipeBook.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository  extends JpaRepository<User, Long> {
    Optional<User> findByEmailAndPassword(String email, String passowrd);
}
