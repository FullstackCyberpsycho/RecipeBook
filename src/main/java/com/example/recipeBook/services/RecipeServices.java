package com.example.recipeBook.services;

import com.example.recipeBook.models.Recipe;
import com.example.recipeBook.models.User;
import com.example.recipeBook.repository.RecipeRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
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


//    @Cacheable(value = "recipes", key = "'all'")
//    public List<Recipe> findAll(/*Long userId*/) {
//        return repository.findAll();
//        //return repository.findAllById(userId);
//    }

    /*//
    @Cacheable(value = "recipes", key = "'user:' + #userId")
    public List<Recipe> findAllById(Long userId) {
        return repository.findAllById(userId);
    }*/

    //
    @Cacheable(value = "recipes", key = "'user:' + #userId")
    public List<Recipe> findAllByUser(Long userId) {
        return repository.findByUserId(userId);
    }

    /*@Cacheable(value = "recipe", key = "#id")
    public Recipe findById(long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Рецепт не найден"));
    }*/

    //
    @Cacheable(value = "recipe", key = "'recipe:' + #id")
    public Recipe findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Рецепт не найден"));
    }


    /*//@CacheEvict(value = {"recipes", "recipe"}, allEntries = true)
    @Cacheable(value = {"recipes", "recipe"}, key = "'user:' + #userId")
    public Recipe save(Recipe recipe, User user) {
        recipe.setUser(user);
        return repository.save(recipe);
    }*/

    //
    @CacheEvict(value = "recipes", key = "'user:' + #user.id")
    public Recipe save(Recipe recipe, User user) {
        recipe.setUser(user);
        return repository.save(recipe);
    }

    /*//@CacheEvict(value = {"recipes", "recipe"}, allEntries = true)
    @CacheEvict(value = "recipes", key = "'user:' + #user.id")
    //@CacheEvict(value = "recipes", key = "#id")
    public void deleteById(long id, User user) {
        repository.deleteById(id);
    }*/

    //
    @Transactional
    @CacheEvict(value = {"recipes", "recipe"}, key = "'user:' + #userId", allEntries = false)
    public void deleteById(Long id, Long userId) {
        Recipe r = repository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new EntityNotFoundException("Recipe not found or not owned by user"));
        repository.deleteById(id);
    }


    /*@CacheEvict(value = {"recipes", "recipe"}, allEntries = true)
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
    }*/

    @Transactional
    @CacheEvict(value = {"recipes", "recipe"}, allEntries = true)
    public Recipe update(Long id, Long userId, Recipe updatedData) {
        Recipe recipe = repository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new EntityNotFoundException("Рецепт не найден или принадлежит другому пользователю"));

        recipe.setTitle(updatedData.getTitle());
        recipe.setDescription(updatedData.getDescription());
        recipe.setIngredients(updatedData.getIngredients());
        recipe.setInstructions(updatedData.getInstructions());
        recipe.setCookingTime(updatedData.getCookingTime());
        recipe.setCategory(updatedData.getCategory());
        recipe.setDifficulty(updatedData.getDifficulty());
        recipe.setImage_url(updatedData.getImage_url());

        return repository.save(recipe);
    }

    /*@Cacheable(value = "recipes", key = "'title:asc'")
    public List<Recipe> findAllSortedTitleASC() {
        return repository.findAll(Sort.by("title"));
    }*/

    //
    /*@Cacheable(value = "recipes", key = "'user:' + #userId + ':title:asc'")
    public List<Recipe> findAllSortedTitleASC(Long userId) {
        return repository.findByUserId(userId, Sort.by("title"));
    }


    /*@Cacheable(value = "recipes", key = "'title:desc'")
    public List<Recipe> findAllSortedTitleDESC() {
        return repository.findAll(Sort.by(Sort.Direction.DESC, "title"));
    }*

    /
    @CacheEvict(value = "recipes", key = "user:' + #userId + ':title:asc'")
    public List<Recipe> findAllSortedTitleDESC(Long userId) {
        return repository.findByUserId(userId, Sort.by("title"));
    }*/

   //
    @Cacheable(value = "recipes", key = "'user:' + #userId + ':title:asc'")
    public List<Recipe> findAllSortedTitleASC(Long userId) {
        return repository.findByUserId(userId, Sort.by(Sort.Direction.ASC, "title"));
    }

    //
    @Cacheable(value = "recipes", key = "'user:' + #userId + ':title:desc'")
    public List<Recipe> findAllSortedTitleDESC(Long userId) {
        return repository.findByUserId(userId, Sort.by(Sort.Direction.DESC, "title"));
    }


    /*@Cacheable(value = "recipes", key = "'cooking:asc'")
    public List<Recipe> findAllSortedCooking_timeASC() {
        return repository.findAll(Sort.by("cookingTime"));
    }

    @Cacheable(value = "recipes", key = "'cooking:desc'")
    public List<Recipe> findAllSortedCooking_timeDESC() {
        return repository.findAll(Sort.by(Sort.Direction.DESC, "cookingTime"));
    }
    }*/
}