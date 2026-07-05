package com.smarttracker;

import java.util.ArrayList;
import java.util.List;

public class HabitTracker {
    private final List<Habit> habits;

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

    public int completedHabitsCount(){
        int completedCount = 0;
        for(Habit h : habits){
            if(h.isCompleted()){
                completedCount++;
            }
        }
        return completedCount;
    }
}
