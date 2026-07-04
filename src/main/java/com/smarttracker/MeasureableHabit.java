package com.smarttracker;

public class MeasureableHabit extends Habit{

    private final double target;
    private double currentProgress;

    public MeasureableHabit(String name, double target){
        super(name);
        this.target = target;
        this.currentProgress = 0.0;
    }

    public void addProgress(double progress){
        this.currentProgress += progress;

        if(this.currentProgress >= this.target){
            this.markAsDone();
        }
    }
}
