package com.recipe.ingredients.ingredient;

public class IngredientsNotFoundException extends RuntimeException {
    public IngredientsNotFoundException(String message) {
        super(message);
    }
}
