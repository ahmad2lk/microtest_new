package com.example.step;


import jakarta.persistence.*;
import lombok.*;


import java.io.Serializable;



@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "steps")
public class Step implements Serializable {


    @Id
    @SequenceGenerator(
            name = "step_sequence",
            sequenceName = "step_sequence",
            allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE,
            generator = "step_sequence"
    )
    @Column( name = "step_id",
            nullable = false ,
            updatable = false )
    private Long id;

    private Long recipeId;



}
