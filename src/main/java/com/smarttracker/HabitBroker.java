package com.smarttracker;

public class HabitBroker {
    private final HabitServer server;

    //Telling the Broker which server it works for.
    public HabitBroker(HabitServer server){
        this.server = server;
    }

    //The method the user would call to send a message.
    public void sendMessage(HabitMessage message){
        //Broker delivers messeage onwards to the server
        this.server.handleMessage(message);
    }
}
