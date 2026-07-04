package com.smarttracker;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HabitMessageTest {

    @Test
    void shouldCreateMessageWithTypeAndData() {
        HabitMessage msg = new HabitMessage("ADD_HABIT", "Løb 5 km");
        assertEquals("ADD_HABIT", msg.getType());
        assertEquals("Løb 5 km", msg.getData());
    }
}
