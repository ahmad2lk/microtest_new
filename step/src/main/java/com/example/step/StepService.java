package com.example.step;


import com.example.step.client.IngredientStepClient;
import com.example.step.client.InstructionClient;
import com.example.step.response.IngredientStepResponse;
import com.example.step.response.InstructionResponse;
import com.example.step.response.StepResponse;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.stream.Collectors;


@Service
public class StepService {

    private final StepRepo stepRepo;
    private final InstructionClient instructionClient;
    private final IngredientStepClient ingredientStepClient;


    public StepService(StepRepo stepRepo, InstructionClient instructionClient, IngredientStepClient ingredientStepClient) {
        this.stepRepo = stepRepo;

        this.instructionClient = instructionClient;

        this.ingredientStepClient = ingredientStepClient;
    }


    public Step addStep(Step step) {

        return stepRepo.save(step);
    }


    @Transactional
    public void deleteStepByRecipeID(Long recipeId) {

        stepRepo.deleteByRecipeId(recipeId);
    }

    public List<StepResponse> findAllSteps(String jwtToken) {

        List<Step> stepList = stepRepo.findAll();
        List<StepResponse> stepResponses = new ArrayList<>();

        for (Step step : stepList) {
            Long stepId = step.getId();
            List<InstructionResponse> instructionList = new ArrayList<>();
            List<IngredientStepResponse> ingredientStepList = new ArrayList<>();

            for (InstructionResponse instruction : instructionClient.findAllInstruction(jwtToken)) {
                if (instruction.getStepId().equals(stepId)) {
                    instructionList.add(instruction);
                }
            }

            for (IngredientStepResponse ingredientStep : ingredientStepClient.findAllIngredientStep(jwtToken)) {
                if (ingredientStep.getStepId().equals(stepId)) {
                    ingredientStepList.add(ingredientStep);
                }
            }

            StepResponse stepResponse = new StepResponse();
            stepResponse.setId(step.getId());
            stepResponse.setRecipeId(step.getRecipeId());
            stepResponse.setInstructions(instructionList);
            stepResponse.setIngredientSteps(ingredientStepList);

            stepResponses.add(stepResponse);
        }


        return stepResponses;
    }



    public Step findStepById(Long id) {
        return (Step) stepRepo.findStepById(id).orElseThrow(()
                -> new StepNotFoundException("Step by id " + id + "was not found "));
    }


    public List<StepResponse> findAllStepsByRecipe(String jwtToken,Long recipeId) {
        List<Step> steps = stepRepo.findAllByRecipeId(recipeId);


        return steps.parallelStream()
                .map(step -> {
                    StepResponse stepResponse = new StepResponse();
                    Long stepId = step.getId();
                    List<InstructionResponse> instructionList = instructionClient.findAllInstructionsByStep(jwtToken,stepId);
                    List<IngredientStepResponse> ingredientStepList = ingredientStepClient.findAllIngredientStepsByStep(jwtToken,stepId);
                    stepResponse.setId(step.getId());
                    stepResponse.setRecipeId(step.getRecipeId());
                    stepResponse.setInstructions(instructionList);
                    stepResponse.setIngredientSteps(ingredientStepList);
                    return stepResponse;
                })
                .collect(Collectors.toList());
    }




}
