package com.rps;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HabitTest {

    @Test
    void shouldCreateHabitWithNameAndCompletenessStatus(){
        //Arrange and Act
        Habit myHabit = new Habit("Løb 5 km");

        //Assert
        assertEquals("Løb 5 km", myHabit.getName(), "The name of the habit is not saved correctly");
        assertFalse(myHabit.isCompleted(), "A new habit should not be completed as a standard");
    }
}
