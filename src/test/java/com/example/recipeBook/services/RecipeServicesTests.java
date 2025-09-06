package com.example.recipeBook.services;

import com.example.recipeBook.repository.RecipeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class RecipeServicesTests {

    @Mock
    private RecipeRepository repository;

    @InjectMocks
    private RecipeServices services;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testFindAll() {

    }

}
