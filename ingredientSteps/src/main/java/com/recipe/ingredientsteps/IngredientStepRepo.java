package com.recipe.ingredientsteps;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

@Repository
public interface IngredientStepRepo extends JpaRepository<IngredientStep,Long > {
    Optional<Object> findIngredientStepById(Long id);

    @Transactional
    IngredientStep save(IngredientStep ingredientStep);

    List<IngredientStep> findAllByStepId(Long stepId);


}
