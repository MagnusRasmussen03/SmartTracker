package com.smarttracker;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AnalyticsServiceTest {

    @Test
    void shouldRunDockerAndReturnOutput() {
        // Arrange
        AnalyticsService analyticsService = new AnalyticsService();

        // Act
        String result = analyticsService.runABTest("1,0,1,1,0,1", "1,1,1,0,1,1");

        // Assert
        assertNotNull(result, "Docker result should not be null");
        assertTrue(result.contains("p-value"), "Output should contain a p-value from the R-script");
    }
}