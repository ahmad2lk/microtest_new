package com.recipe.foods.food;


import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/v1/food")
public class FoodController {


    private final FoodService foodService;


    public FoodController(FoodService foodService) {

        this.foodService = foodService;
    }

    @GetMapping("/all")
    @PreAuthorize("@authorizationService.getUserRole() == 'ADMIN'")
    public ResponseEntity<List<Food>> getAllFoods(  @RequestHeader(HttpHeaders.AUTHORIZATION) String jwtToken) {
        List<Food> foods = foodService.findAllFoods(jwtToken);
        return new ResponseEntity<>(foods, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Food> getFoodById(@PathVariable("id") Long id) {
        Food food = foodService.findFoodById(id);
        return new ResponseEntity<>(food, HttpStatus.OK);
    }



    @PostMapping("/add")
    @PreAuthorize("@authorizationService.getUserRole() == 'ADMIN'")
    public ResponseEntity<Food> addFood(@RequestBody Food food) {

        Food newFood = foodService.addFood(food);

        return new ResponseEntity<>(newFood, HttpStatus.CREATED);
    }


    @GetMapping("/food/{ingredient-id}")
    @PreAuthorize("@authorizationService.getUserRole() == 'ADMIN'")
    public ResponseEntity<Food> getAllFoodsByIngredientID(@PathVariable Long ingredientId,
                                                          @RequestHeader(HttpHeaders.AUTHORIZATION) String jwtToken) {
        Food food = foodService.getFoodsByingredientId(ingredientId,jwtToken);
        return new ResponseEntity<Food>(food, HttpStatus.OK);
    }




}
