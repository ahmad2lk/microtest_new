package com.recipe.instructions.instruction;


import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "instructions")
public class Instruction implements Serializable {

    @Id
    @SequenceGenerator(
            name = "instruction_sequence",
            sequenceName = "instruction_sequence",
            allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE,
            generator = "instruction_sequence"
    )
    @Column( name = "instruction_id",
            nullable = false ,
            updatable = false )
    private Long id;

    @Column( name = "description",
            nullable = false)
            private String description;

    private String type;


    private Integer duration;

    private Integer    mixingLevel;

    private Integer  temperature;


    private Long  stepId;



}
