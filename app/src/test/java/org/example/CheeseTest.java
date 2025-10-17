package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CheeseTest {

    @Test
    void testCheeseInitialization() {
        Cheese c = new Cheese("1", "Cow", "Pasteurized");
        assertEquals("1", c.getId());
        assertEquals("Cow", c.getMilkType());
        assertEquals("Pasteurized", c.getProperty());
    }
}