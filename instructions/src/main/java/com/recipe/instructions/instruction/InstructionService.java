package com.recipe.instructions.instruction;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.stream.Collectors;

@Service
public class InstructionService {


    private final InstructionRepo instructionRepo;


    @Autowired
    public InstructionService(InstructionRepo instructionRepo) {
        this.instructionRepo = instructionRepo;

    }


    public Instruction addInstruction(Instruction instruction) {

        return instructionRepo.save(instruction);

    }

    public List<Instruction> findAllInstructions() {
        return instructionRepo.findAll();
    }

    public Instruction findInstructionById(Long id) {
        return (Instruction) instructionRepo.findInstructionById(id).orElseThrow(()
                -> new InstructionNotFoundException("Instruction by id " + id + "was not found "));
    }


    public List<Instruction> findAllInstructionsByStepId(String jwtToken, Long stepId) {
        List<Instruction> instructions = instructionRepo.findAllByStepId(stepId);

        List<Instruction> instructionResponses = instructions.stream().map(instruction -> {
            Instruction instructionResponse = new Instruction();

            instructionResponse.setId(instruction.getId());
            instructionResponse.setType(instruction.getType());
            instructionResponse.setDescription(instruction.getDescription());
            instructionResponse.setTemperature(instruction.getTemperature());
            instructionResponse.setMixingLevel(instruction.getMixingLevel());
            instructionResponse.setStepId(instruction.getStepId());

            return instructionResponse;
        }).collect(Collectors.toList());

        return instructionResponses;
    }


}


