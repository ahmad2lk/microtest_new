package com.recipe.foods.food;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;



@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "foods")
public class Food  {

    @Id
    @SequenceGenerator(
            name = "food_sequence",
            sequenceName = "food_sequence",
            allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE,
            generator = "food_sequence"
    )
    @Column(name = "food_id",
            nullable = false,
            updatable = false)
    private Long id;


    private String consistency;


    private String unit;

    private Long ingredientStepId;


    private Long ingredientId;


}