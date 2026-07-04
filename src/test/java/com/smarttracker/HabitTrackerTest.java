package com.smarttracker;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HabitTrackerTest {

    @Test
    void shouldAddHabitToTracker(){
        //Arrange
        HabitTracker tracker = new HabitTracker();
        Habit myHabit = new Habit ("Drink 2 litres of water");

        //Act
        tracker.addHabit(myHabit);

        //Assert
        assertEquals(1, tracker.getTotalHabits(), "Tracker should have exactly 1 habit");
    }
}
