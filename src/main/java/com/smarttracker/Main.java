package com.smarttracker;

public class Main {
    public static void main(String[] args) {
        System.out.println("-----Starting SmartTracker-----");

        HabitServer server = new HabitServer();
        HabitBroker broker = new HabitBroker(server);

        System.out.println("Client: Sending message to broker, to add a water-habit");
        HabitMessage msg1 = new HabitMessage("ADD_HABIT", "Drink 2 litres of water");
        broker.sendMessage(msg1);

        System.out.println("Client: Sending message to broker, to add run-habit");
        HabitMessage msg2 = new HabitMessage("ADD_HABIT", "Run 5 km");
        broker.sendMessage(msg2);

        System.out.println("\nBackend Status");
        System.out.println("Number of habits saved on the server: "+ server.getTotalHabits());

        System.out.println("\n----- Analytics Engine -----");
        System.out.println("Retrieving A/B-tests from R...");

        //Dårligt design (fx lille grå "succes" knap)
        String designAData = "1,0,1,0,0,1,0,1,0,0,1,0,1,0,0";
        //Godt design (fx stor neongrøn "succes" knap)
        String designBData = "1,1,1,0,1,1,1,1,0,1,1,1,1,1,1";

        AnalyticsService analyticsService = new AnalyticsService();
        String abTestResult = analyticsService.runABTest(designAData, designBData);

        System.out.println("Result:\n");
        System.out.println(abTestResult);
        System.out.println("----------------------------");
    }
}
