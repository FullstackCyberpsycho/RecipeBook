package com.example.recipeBook.controllers;

import com.example.recipeBook.models.Recipe;
import com.example.recipeBook.services.RecipeServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/recipes")
public class RecipeBookRestController {
    private RecipeServices services;

    @Autowired
    public RecipeBookRestController(RecipeServices services) {
        this.services = services;
    }
    
    @GetMapping("/")
    public List<Recipe> getAllRecipes() {
        return services.findAll();
    }

    @GetMapping("/{id}")
    public Recipe getRecipe(@PathVariable long id) {
        return services.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Recipe addRecipe(@RequestBody @Valid Recipe recipe ) {
        return services.save(recipe);
    }

    @PutMapping("/{id}")
    private Recipe updateRecipe(@PathVariable long id, @RequestBody @Valid Recipe recipe){
        return services.update(id, recipe.getTitle(), recipe.getDescription(), recipe.getIngredients(),
                recipe.getIngredients(), recipe.getCookingTime(), recipe.getCategory(), recipe.getDifficulty(),
                recipe.getImage_url());
    }

    @DeleteMapping("/{id}")
    public void deleteRecipe(@PathVariable long id) {
        services.deleteById(id);
    }

    @GetMapping("/sorted-title-ASC")
    public List<Recipe> getFindAllSortedTitleASC() {
        return services.findAllSortedTitleASC();
    }

    @GetMapping("/sorted-title-DESC")
    public List<Recipe> getFindAllSortedTitleDESC() {
        return services.findAllSortedTitleDESC();
    }

    @GetMapping("/sorted-cooking_time-ASC")
    private List<Recipe> getFindAllSortedCooking_timeASC() {
        return services.findAllSortedCooking_timeASC();
    }

    @GetMapping("/sorted-cooking_time-DESC")
    private List<Recipe> getFindAllSortedCooking_timeDESC() {
        return services.findAllSortedCooking_timeDESC();
    }
}