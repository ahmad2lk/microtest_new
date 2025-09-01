package com.recipe.foods.food;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

@Repository
public interface FoodRepo extends JpaRepository<Food,Long > {

    Optional<Food> findFoodById(Long id);

    Optional<Food> findFoodByIngredientStepId(Long ingredientStepId);

    List<Food> findAllByIngredientId(Long ingredientId);
    Optional <Food> findByIngredientId(Long ingredientId);
}
