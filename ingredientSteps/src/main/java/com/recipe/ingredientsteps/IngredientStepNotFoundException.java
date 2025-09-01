package com.recipe.ingredientsteps;

public class IngredientStepNotFoundException extends RuntimeException {
    public IngredientStepNotFoundException(String message) {
        super(message);
    }
}
