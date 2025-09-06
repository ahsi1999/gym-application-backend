package com.CN.Gym.model;


import com.fasterxml.jackson.annotation.JsonBackReference;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import javax.persistence.*;

/*
    This is the entity class, complete this class by doing the following:
    a. Add the required annotations for making this class an entity.
    b. Add the required lombok annotations for getter, setter and constructors
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "workout")
public class Workout {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String workoutName;
    private String description;
    private String difficultyLevel;
    private int duration;
    
    @ManyToOne                        // FETCH REMOVED
    @JoinColumn(name = "user_id")  // foreign key column in "workout" table
    @JsonBackReference             // prevents infinite recursion in JSON
    @ToString.Exclude 
    private User user;
}
