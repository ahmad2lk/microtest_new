package com.recipe.instructions.instruction;

public class InstructionNotFoundException extends RuntimeException {
    public InstructionNotFoundException(String message ) {

        super(message);
    }
}
