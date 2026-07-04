package com.smarttracker;

public class Habit {
    private final String name;
    private boolean isCompleted;

    public Habit(String name){
        this.name = name;
        this.isCompleted = false;
    }

    public void markAsDone(){
        this.isCompleted = true;
    }

    /*
    Accessor methods
     */
    public boolean isCompleted() {
        return isCompleted;
    }

    public String getName() {
        return name;
    }

}
