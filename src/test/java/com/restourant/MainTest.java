package com.restourant;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {
    @Test
    void shouldAddTwoNumbers() {
        int result = Main.add(2, 3);

        assertEquals(5, result);
    }
}