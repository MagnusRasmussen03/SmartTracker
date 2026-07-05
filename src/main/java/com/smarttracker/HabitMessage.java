package com.smarttracker;

public class HabitMessage {
    private final String type;
    private final String data;

    public HabitMessage(String type, String data) {
        this.type = type;
        this.data = data;
    }
    public String getType() {
        return this.type;
    }
    public String getData() {
        return this.data;
    }
}
