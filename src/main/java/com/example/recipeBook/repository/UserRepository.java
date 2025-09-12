package com.example.recipeBook.repository;

import com.example.recipeBook.models.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository  extends JpaRepository<Recipe, Long> {
}
