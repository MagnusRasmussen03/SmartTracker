package com.smarttracker;

public class HabitServer {
    private HabitTracker tracker;

    public HabitServer(){
        //Server creates its own internal HabitTracker, once initiated
        this.tracker = new HabitTracker();
    }

    //Reciever method, the Broker uses.
    public void handleMessage(HabitMessage message){
        if ("ADD_HABIT".equals(message.getType())){
            //Unpacking the data (fx "Drink water") and creates the habit.
            Habit newHabit = new Habit(message.getData());
            this.tracker.addHabit(newHabit);
        }
    }

    public int getTotalHabits(){
        return this.tracker.getTotalHabits();
    }
}
