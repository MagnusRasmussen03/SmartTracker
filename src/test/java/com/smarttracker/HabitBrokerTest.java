package com.smarttracker;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HabitBrokerTest {

    @Test
    void shouldRouteMessageToServer() {
        HabitServer server = new HabitServer();

        HabitBroker broker = new HabitBroker(server);

        //Creating message
        HabitMessage message = new HabitMessage("ADD_HABIT", "Run 5 km");

        // Sending message to broker, not directly to server.
        broker.sendMessage(message);

        assertEquals(1, server.getTotalHabits(), "Broker should have sent the message to the server");
    }
}