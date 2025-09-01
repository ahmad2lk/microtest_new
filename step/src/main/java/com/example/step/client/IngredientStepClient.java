package com.example.step.client;

import com.example.step.response.IngredientStepResponse;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

@FeignClient(name = "ingredientSteps-service", url = "${application.config.ingredientSteps-url}")
public interface IngredientStepClient {

    @GetMapping("/ingredientSteps/{step-id}")
    List<IngredientStepResponse> findAllIngredientStepsByStep(@RequestHeader("Authorization") String jwtToken,
                                                              @PathVariable("step-id") Long stepId);

    @GetMapping("/all")
    List<IngredientStepResponse> findAllIngredientStep(@RequestHeader("Authorization") String jwtToken);

}
