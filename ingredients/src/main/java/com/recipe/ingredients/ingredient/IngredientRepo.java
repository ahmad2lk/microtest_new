package com.recipe.ingredients.ingredient;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

@Repository
public interface IngredientRepo extends JpaRepository<Ingredient,Long > {
    Optional<Object> findIngredientsById(Long id);

    List<Ingredient> findAllByRecipeId(Long recipeId);

    void deleteByRecipeId(Long recipeId);
}
