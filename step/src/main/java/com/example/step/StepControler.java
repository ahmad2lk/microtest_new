package com.example.step;

import com.example.step.response.StepResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/step")
@PreAuthorize("@authorizationService.getUserRole() == 'ADMIN'")
public class StepControler {


    private final StepService stepService;


    public StepControler(StepService stepService) {
        this.stepService = stepService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<StepResponse>> getAllSteps(@RequestHeader(HttpHeaders.AUTHORIZATION) String jwtToken) {
        List<StepResponse> stepResponses = stepService.findAllSteps(jwtToken);
        return new ResponseEntity<>(stepResponses, HttpStatus.OK);
    }


    @GetMapping("/{id}")
    //@PreAuthorize("@customAuthorizationService.hasAdminRole(principal)")
    public ResponseEntity<Step> getStepById(@PathVariable("id") Long id) {
        Step step = stepService.findStepById(id);
        return new ResponseEntity<>(step, HttpStatus.OK);
    }


    @PostMapping("/add")
    //@PreAuthorize("@customAuthorizationService.hasAdminRole(principal)")
    public ResponseEntity<Step> addStep(@RequestBody Step step) {
        Step newStep = stepService.addStep(step);
        return new ResponseEntity<>(newStep, HttpStatus.CREATED);
    }


    @GetMapping("/recipe/{recipe-id}")
    //@PreAuthorize("@customAuthorizationService.hasAdminRole(principal)")
    public ResponseEntity<List<StepResponse>> findAllStepsByRecipe(@RequestHeader(HttpHeaders.AUTHORIZATION) String jwtToken,@PathVariable("recipe-id") Long recipeId) {
        List<StepResponse> steps = stepService.findAllStepsByRecipe(jwtToken, recipeId);
        return ResponseEntity.ok(steps);
    }

    @DeleteMapping("/{recipe-id}")
    //@PreAuthorize("@customAuthorizationService.hasAdminRole(principal)")
    public ResponseEntity<?> deleteByRecipeId(@PathVariable("recipe-id") Long recipeId) {
        log.info("Received delete  request");
        stepService.deleteStepByRecipeID(recipeId);
        return new ResponseEntity<>(HttpStatus.OK);
    }


}
