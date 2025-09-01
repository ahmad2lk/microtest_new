package com.recipe.ingredientsteps;


import com.recipe.ingredientsteps.client.FoodClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.stream.Collectors;

@Service public class IngredientStepService {


    private final IngredientStepRepo ingredientStepRepo;
    private final FoodClient foodClient;


    @Autowired
    public IngredientStepService(IngredientStepRepo ingredientStepRepo, FoodClient foodClient) {
        this.ingredientStepRepo = ingredientStepRepo;

        this.foodClient = foodClient;
    }

    public IngredientStep addIngredientStep(IngredientStep ingredientStep) {

        return ingredientStepRepo.save(ingredientStep);

    }

    public List<IngredientStep> findAllIngredientSteps() {


        return ingredientStepRepo.findAll();
    }

    public IngredientStep findIngredientStepById(Long id) {
        return (IngredientStep) ingredientStepRepo.findIngredientStepById(id).orElseThrow(()
                -> new IngredientStepNotFoundException("IngredientStep by id " + id + "was not found "));
    }


    public List<IngredientStepResponse> findAllIngredientStepsByStepId(String jwtToken, Long stepId) {
        List<IngredientStep> ingredientSteps = ingredientStepRepo.findAllByStepId(stepId);

        //FoodResponse food = foodClient.findFoodByIngredientStep(jwtToken, ingredientStepsId);
        List<IngredientStepResponse> ingredientStepResponses = ingredientSteps.stream()
                .map(ingredientStep -> {
                    IngredientStepResponse ingredientStepResponse = new IngredientStepResponse();

                    ingredientStepResponse.setId(ingredientStep.getId());
                    ingredientStepResponse.setQuantity(ingredientStep.getQuantity());
                    ingredientStepResponse.setUnit(ingredientStep.getUnit());
                    ingredientStepResponse.setPresentation(ingredientStep.getPresentation());
                    ingredientStepResponse.setStepId(ingredientStep.getStepId());
                    //ingredientStepResponse.setFood(food);

                    return ingredientStepResponse;
                }).collect(Collectors.toList());

        return ingredientStepResponses;
    }
















}
