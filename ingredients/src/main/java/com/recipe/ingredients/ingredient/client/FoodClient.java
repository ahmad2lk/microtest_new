package com.recipe.ingredients.ingredient.client;




import com.recipe.ingredients.ingredient.response.FoodResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;


@FeignClient(name = "foods-service", url = "${application.config.foods-url}")
public interface FoodClient {

    @GetMapping("/{ingredient-id}")
   FoodResponse  findFoodByIngredientId(@RequestHeader("Authorization") String jwtToken, @PathVariable("ingredient-id") Long ingredientId);


    @GetMapping("/all}")
    List<FoodResponse>  findFood(@RequestHeader("Authorization") String jwtToken);


}
