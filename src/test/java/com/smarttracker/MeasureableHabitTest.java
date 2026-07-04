package com.smarttracker;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MeasureableHabitTest {

    @Test
    void shouldshouldMarkAsCompletedWhenTargetIsReached() {
        MeasureableHabit runHabit = new MeasureableHabit("Run 5.0 km", 5.0);

        runHabit.addProgress(3.0);

        assertFalse(runHabit.isCompleted(), "The habit shouldn't be completed yet");

        runHabit.addProgress(2.0);

        assertTrue(runHabit.isCompleted(), "The habit should be done now");
    }
}
