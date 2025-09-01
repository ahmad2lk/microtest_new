package com.recipe.ingredients.ingredient.response;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;



@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor

public class IngredientResponse {


    private Long id;


    private Integer quantity;


    private String unit;

    private Long recipeId;

    private FoodResponse food;
}
