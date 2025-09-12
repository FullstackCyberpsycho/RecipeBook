package com.example.recipeBook.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "recipes")
public class Recipe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank(message = "Это поле не должно быть пустым!")
    private String title;

    private String description;

    @NotBlank(message = "Это поле не должно быть пустым!")
    private String ingredients;

    @NotBlank(message = "Это поле не должно быть пустым!")
    private String instructions;

    @Min(value = 0, message = "Это поле не должно быть отрицательным!")
    @Column(name = "cooking_time")
    private int cookingTime;

    @NotBlank(message = "Это поле не должно быть пустым!")
    private String category;

    @NotBlank(message = "Это поле не должно быть пустым!")
    private String difficulty;

    private String image_url;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
