package com.recipe.ingredients.ingredient;


import jakarta.persistence.*;
import lombok.*;


import java.io.Serializable;



@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "ingredients")
public class Ingredient implements Serializable {


    @Id
    @SequenceGenerator(
            name = "ingredient_sequence",
            sequenceName = "ingredient_sequence",
            allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE,
            generator = "ingredient_sequence"
    )
    @Column(name = "ingredient_id",
            nullable = false,
            updatable = false)
    private Long id;


    private Integer quantity;


    private String unit;

    private Long recipeId;











}