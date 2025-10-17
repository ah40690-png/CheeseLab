package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CheeseListTest {

    @Test
    void testAddAndCount() {
        CheeseList list = new CheeseList();
        list.addCheese(new Cheese("1", "Cow", "Pasteurized"));
        list.addCheese(new Cheese("2", "Goat", "Raw"));

        assertEquals(2, list.numberOfCheeses());
        assertEquals(1, list.countByProperty("Raw"));
    }
}