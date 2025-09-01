package com.example.step;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface StepRepo extends JpaRepository<Step,Long > {
    Optional<Object> findStepById(Long id);

    List<Step> findAllByRecipeId(Long recipeId);

    void deleteByRecipeId (Long recipeId);
    


}
