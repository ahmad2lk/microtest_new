package com.recipe.ingredientsteps.client;



import com.recipe.ingredientsteps.FoodResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;


@FeignClient(name = "food-service", url = "${application.config.foods-url}")
public interface FoodClient {

    @GetMapping("/foods/{ingredientSteps-id}")
    FoodResponse findFoodByIngredientStep(@RequestHeader("Authorization") String jwtToken, @PathVariable("ingredientSteps-id") Long ingredientStepsId);

}
