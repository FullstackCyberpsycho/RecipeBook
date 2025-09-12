package com.example.recipeBook.repository;
import com.example.recipeBook.models.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Optional;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    List<Recipe> findByUserId(Long userId);
    List<Recipe> findByUserId(Long userId, Sort sort);
    Optional<Recipe> findByIdAndUserId(Long id, Long userId);
}