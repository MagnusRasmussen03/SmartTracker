package com.smarttracker;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HabitServerTest {

    @Test
    void shouldProcessAddHabitMessage() {
        // Arrange
        HabitServer server = new HabitServer();
        HabitMessage message = new HabitMessage("ADD_HABIT", "Drink 2 litres of water");

        // Act
        server.handleMessage(message);

        //Assert
        assertEquals(1, server.getTotalHabits(), "The server should have added 1 habit via the message");
    }
}
