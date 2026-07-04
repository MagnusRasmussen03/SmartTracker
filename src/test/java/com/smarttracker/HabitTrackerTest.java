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

    @Test
    void shouldReturnNumberOfCompletedHabits(){
        //Arrange
        HabitTracker tracker = new HabitTracker();

        Habit habit1 = new Habit ("Read a book");
        Habit habit2 = new Habit ("Drink 2 litres of water");
        Habit habit3 = new Habit ("Touch grass");

        habit1.markAsDone();
        habit3.markAsDone();

        tracker.addHabit(habit1);
        tracker.addHabit(habit2);
        tracker.addHabit(habit3);

        //Act
        int completedCount = tracker.completedHabitsCount();

        //Assert
        assertEquals(2, completedCount, "Tracker should have exactly 2 completed habits");
    }
}
