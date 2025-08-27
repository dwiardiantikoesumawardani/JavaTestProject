package com.testing.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    @DisplayName("Simple test to check true condition")
    void testTrueCondition() {
        assertTrue(5 > 2, "5 should be greater than 2");
    }

    @Test
    @DisplayName("Another simple test for equality")
    void testEquality() {
        assertEquals("Hello", "Hello", "Strings should match");
    }
}
