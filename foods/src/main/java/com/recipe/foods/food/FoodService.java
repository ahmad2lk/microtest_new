package com.recipe.foods.food;


import org.springframework.stereotype.Service;


import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FoodService {

    private final FoodRepo foodRepo;



    public FoodService(FoodRepo foodRepo) {
        this.foodRepo = foodRepo;
    }


    public Food addFood(Food newFood) {

        return foodRepo.save(newFood);
    }



    public List<Food> findAllFoods(String jwtToken) {
        return foodRepo.findAll();
    }

    public Food findFoodById(Long id) {
        return foodRepo.findFoodById(id)
                .orElseThrow(() -> new FoodNotFoundException("Food by id " + id + " was not found"));
    }

    public Food findFoodByIngredientStepId(Long ingredientStepId) {
        return foodRepo.findFoodByIngredientStepId(ingredientStepId)
                .orElseThrow(() -> new FoodNotFoundException("Food by ingredientStepId " + ingredientStepId + " was not found"));
    }

    public List<Food> getAllFoodsByFoodId(Long foodId, String jwtToken) {
        List<Food> foods = foodRepo.findAllById(Collections.singleton(foodId));
        List<Food> foodResponses = foods.stream()
                .map(food -> {
                    Food foodResponse = new Food();
                    foodResponse.setId(food.getId());
                    foodResponse.setUnit(food.getUnit());
                    foodResponse.setConsistency(food.getConsistency());
                    foodResponse.setIngredientStepId(food.getIngredientStepId());
                    return foodResponse;
                })
                .collect(Collectors.toList());
        return foodResponses;
    }

    public Food getFoodsByingredientId(Long ingredientId, String jwtToken) {
        return foodRepo.findByIngredientId(ingredientId)
                .orElseThrow(() -> new FoodNotFoundException("Food by ingredientStepId " + ingredientId + " was not found"));
    }
}