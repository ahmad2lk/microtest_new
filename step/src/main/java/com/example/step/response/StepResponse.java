package com.example.step.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
public class StepResponse {

    private Long id;

    private Long recipeId;

    private List<InstructionResponse> instructions;
    private List<IngredientStepResponse> ingredientSteps;


}
