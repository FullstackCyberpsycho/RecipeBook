package com.example.recipeBook.services;

import com.example.recipeBook.models.Recipe;
import com.example.recipeBook.repository.RecipeRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecipeServices {
    private RecipeRepository repository;

    @Autowired
    public RecipeServices(RecipeRepository repository) {
        this.repository = repository;
    }

    @Cacheable(value = "recipes", key = "'all'")
    public List<Recipe> findAll() {
        return repository.findAll();
    }

    @Cacheable(value = "recipe", key = "#id")
    public Recipe findById(long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Рецепт не найден"));
    }

    @CacheEvict(value = {"recipes", "recipe"}, allEntries = true)
    public Recipe save(Recipe recipe) {
        return repository.save(recipe);
    }

    @CacheEvict(value = {"recipes", "recipe"}, allEntries = true)
    public void deleteById(long id) {
        repository.deleteById(id);
    }

    @CacheEvict(value = {"recipes", "recipe"}, allEntries = true)
    public Recipe update(long id, String newTitle, String newDescription, String newIngredients, String newInstructions,
                         int newCooking_time, String newCategory, String newDifficulty, String newImage_url) {
        Optional<Recipe> optionalRecipe = repository.findById(id);
        if (optionalRecipe.isPresent()) {
            Recipe recipe = optionalRecipe.get();
            recipe.setTitle(newTitle);
            recipe.setDescription(newDescription);
            recipe.setIngredients(newIngredients);
            recipe.setInstructions(newInstructions);
            recipe.setCookingTime(newCooking_time);
            recipe.setCategory(newCategory);
            recipe.setDifficulty(newDifficulty);
            recipe.setImage_url(newImage_url);

            return repository.save(recipe);
        } else {
            throw new EntityNotFoundException("Рецепт не найден");
        }
    }

    @Cacheable(value = "recipes", key = "'title:asc'")
    public List<Recipe> findAllSortedTitleASC() {
        return repository.findAll(Sort.by("title"));
    }

    @Cacheable(value = "recipes", key = "'title:desc'")
    public List<Recipe> findAllSortedTitleDESC() {
        return repository.findAll(Sort.by(Sort.Direction.DESC, "title"));
    }

    @Cacheable(value = "recipes", key = "'cooking:asc'")
    public List<Recipe> findAllSortedCooking_timeASC() {
        return repository.findAll(Sort.by("cookingTime"));
    }

    @Cacheable(value = "recipes", key = "'cooking:desc'")
    public List<Recipe> findAllSortedCooking_timeDESC() {
        return repository.findAll(Sort.by(Sort.Direction.DESC, "cookingTime"));
    }
}