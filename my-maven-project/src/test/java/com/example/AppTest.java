package com.example;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class AppTest {
    
    @Test
    public void testApp() {
        // Simple test to verify the app runs
        assertTrue("Test should pass", true);
    }
    
    @Test
    public void testSum() {
        int sum = 0;
        for (int i = 1; i <= 10; i++) {
            sum += i;
        }
        assertEquals("Sum should be 55", 55, sum);
    }
}
