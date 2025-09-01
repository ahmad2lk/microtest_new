package com.recipe.ingredients.ingredient;


import com.recipe.ingredients.ingredient.response.FoodResponse;
import com.recipe.ingredients.ingredient.response.IngredientResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/ingredient")
@PreAuthorize("@authorizationService.getUserRole() == 'ADMIN'")
public class IngredientController {


    private final IngredientService ingredientService;

    public IngredientController(IngredientService ingredientService){
        this.ingredientService= ingredientService;
    }

    @GetMapping("/all")
    @PreAuthorize("@authorizationService.getUserRole() == 'ADMIN'")
    public ResponseEntity<List<?>> getAllIngredients(@RequestHeader(HttpHeaders.AUTHORIZATION)String jwtToken ) {
        List<IngredientResponse> ingredients = ingredientService.findAllIngredients(jwtToken);
            return new ResponseEntity<>(ingredients, HttpStatus.OK);
    }

    @GetMapping("/{id}")
   // @PreAuthorize("@customAuthorizationService.hasAdminRole(principal)")
    public ResponseEntity<Ingredient> getIngredientById(@RequestHeader(HttpHeaders.AUTHORIZATION)String jwtToken ,@PathVariable("id") Long id) {
        Ingredient ingredient = ingredientService.findIngredientById(id ,jwtToken);
        return new ResponseEntity<>(ingredient, HttpStatus.OK);
    }



    @PostMapping("/add")
    @PreAuthorize("@authorizationService.getUserRole() == 'ADMIN'")
    public ResponseEntity<Ingredient> addIngredient(@RequestBody Ingredient ingredient) {
        Ingredient newIngredient = ingredientService.addIngredient(ingredient);
        return new ResponseEntity<>(newIngredient, HttpStatus.CREATED);
    }





    @DeleteMapping("/{recipe-id}")
    //@PreAuthorize("@customAuthorizationService.hasAdminRole(principal)")
    public ResponseEntity<?> deleteAllIngredientsByRecipeID(@PathVariable("recipe-id") Long recipeId) {
         ingredientService.deleteIngredientByRecipeID(recipeId);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
