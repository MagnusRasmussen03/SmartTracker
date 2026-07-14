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

        AnalyticsService analyticsService = new AnalyticsService();
        String abTestResult = analyticsService.runABTest();

        System.out.println("Result:\n");
        System.out.println(abTestResult);
        System.out.println("----------------------------");
    }
}
