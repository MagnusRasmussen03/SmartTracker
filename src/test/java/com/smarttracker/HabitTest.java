package com.smarttracker;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HabitTest {

    @Test
    void shouldCreateHabitWithNameAndCompletenessStatus(){
        //Arrange and Act
        Habit myHabit = new Habit("Run 5 km");

        //Assert
        assertEquals("Run 5 km", myHabit.getName(), "The name of the habit is not saved correctly");
        assertFalse(myHabit.isCompleted(), "A new habit should not be completed as a standard");
    }

    @Test
    void shouldMarkAsDone(){
        //Arrange and Act
        Habit myHabit = new Habit("Read 10 pages");

        myHabit.markAsDone();

        //Assert
        assertEquals(true, myHabit.isCompleted(), "The habit should be marked as done");
    }
}
