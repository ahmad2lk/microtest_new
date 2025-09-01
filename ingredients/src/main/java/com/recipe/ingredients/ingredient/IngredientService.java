package com.recipe.ingredients.ingredient;



import com.recipe.ingredients.ingredient.client.FoodClient;
import com.recipe.ingredients.ingredient.response.FoodResponse;
import com.recipe.ingredients.ingredient.response.IngredientResponse;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
 public class IngredientService {

    private final IngredientRepo ingredientRepo;
    private final FoodClient foodClient;




    public Ingredient addIngredient(Ingredient newIngredient) {


        return ingredientRepo.save(newIngredient);
    }
    public List<Ingredient> findAll(String jwtToken){
       return ingredientRepo.findAll();

    }

    public Ingredient findIngredientById(Long id, String jwtToken) {
        Ingredient ingredient = ingredientRepo.findById(id)
                .orElseThrow(() -> new IngredientsNotFoundException("Ingredient by id " + id + " was not found"));
        return ingredient;
    }



    public List<IngredientResponse> findAllIngredients(String jwtToken) {
        List<Ingredient> ingredientList = ingredientRepo.findAll();

        return ingredientList.stream()
                .map(ingredient -> {
                    Long ingredientId = ingredient.getId();
                    FoodResponse allFood = foodClient.findFoodByIngredientId(jwtToken, ingredientId);
                    log.info("Successfully retrieved the list of allFoods: " + allFood);

                    IngredientResponse ingredientResponse = new IngredientResponse();
                    ingredientResponse.setId(ingredientId);
                    ingredientResponse.setUnit(ingredient.getUnit());
                    ingredientResponse.setQuantity(ingredient.getQuantity());
                    ingredientResponse.setRecipeId(ingredient.getRecipeId());
                    ingredientResponse.setFood(allFood);

                    return ingredientResponse;
                })
                .collect(Collectors.toList());


    }









    @Transactional
    public void deleteIngredientByRecipeID(Long recipeId) {

        ingredientRepo.deleteByRecipeId(recipeId);
    }


}




