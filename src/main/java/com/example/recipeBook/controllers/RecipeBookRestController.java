package com.example.recipeBook.controllers;

import com.example.recipeBook.models.Recipe;
import com.example.recipeBook.models.User;
import com.example.recipeBook.services.RecipeServices;
import com.example.recipeBook.services.UserServices;
import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/recipes")
public class RecipeBookRestController {
    private RecipeServices services;
    private UserServices userServices;

    @Autowired
    public RecipeBookRestController(RecipeServices services, UserServices userServices) {
        this.services = services;
        this.userServices = userServices;
    }

    /*@GetMapping("/")
    public List<Recipe> getAllRecipes() {
        return services.findAll();
    }*/

    @GetMapping
    public List<Recipe> getAllRecipes(HttpSession httpSession) {
        Long userId = (Long) httpSession.getAttribute("userId");
       return services.findAllByUser(userId);
    }



    @GetMapping("/{id}")
    public Recipe getRecipe(@PathVariable long id, HttpSession httpSession) {
        Long userId = (Long) httpSession.getAttribute("userId");
        //return services.findById(id);
        return services.findById(userId);
    }

    /*@PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Recipe addRecipe(@RequestBody @Valid Recipe recipe) {
        return services.save(recipe);
    }*/

    @PostMapping
    public ResponseEntity<Recipe> addRecipe(@RequestBody Recipe recipe, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        User user = userServices.findById(userId);//.orElseThrow("");
        Recipe saved = services.save(recipe, user);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }


    /*@PutMapping("/{id}")
    private Recipe updateRecipe(@PathVariable long id, @RequestBody @Valid Recipe recipe) {
        return services.update(id, recipe.getTitle(), recipe.getDescription(), recipe.getIngredients(),
                recipe.getIngredients(), recipe.getCookingTime(), recipe.getCategory(), recipe.getDifficulty(),
                recipe.getImage_url());
    }*/


    /*@DeleteMapping("/{id}")
    public void deleteRecipe(@PathVariable long id) {
        services.deleteById(id);
    }*/

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecipe(@PathVariable Long id, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        services.deleteById(id, userId);
        return ResponseEntity.noContent().build();
    }

    /*@GetMapping("/sorted-title-ASC")
    public List<Recipe> getFindAllSortedTitleASC() {
        return services.findAllSortedTitleASC();
    }*/

    @GetMapping("/sorted-title-ASC")
    public List<Recipe> getFindAllSortedTitleASC(HttpSession httpSession) {
        Long userId = (Long) httpSession.getAttribute("userId");
        return services.findAllSortedTitleASC(userId);
    }

    @GetMapping("/sorted-title-DESC")
    public List<Recipe> getFindAllSortedTitleDESC(HttpSession httpSession) {
        Long userId = (Long) httpSession.getAttribute("userId");
        return services.findAllSortedTitleDESC(userId);
    }

    /*@GetMapping("/sorted-cooking_time-ASC")
    private List<Recipe> getFindAllSortedCooking_timeASC() {
        return services.findAllSortedCooking_timeASC();
    }

    @GetMapping("/sorted-cooking_time-DESC")
    private List<Recipe> getFindAllSortedCooking_timeDESC() {
        return services.findAllSortedCooking_timeDESC();
    }*/
}