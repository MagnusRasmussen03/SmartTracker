package com.smarttracker;

import java.util.ArrayList;
import java.util.List;

public class HabitTracker {
    private List<Habit> habits;

    public HabitTracker(){
        this.habits = new ArrayList<>();
    }

    public void addHabit(Habit habit){
        habits.add(habit);
    }

    /*
    Accessor methods
     */
    public int getTotalHabits(){
        return habits.size();
    }
}
