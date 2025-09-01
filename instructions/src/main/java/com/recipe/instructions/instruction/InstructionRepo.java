package com.recipe.instructions.instruction;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

@Repository
public interface InstructionRepo extends JpaRepository<Instruction,Long > {
    Optional<Object> findInstructionById(Long id);
    List<Instruction> findAllByStepId(Long stepId);
}
