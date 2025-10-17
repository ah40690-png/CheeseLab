package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.FileWriter;

class CheeseReaderTest {

    @Test
    void testReadCheeses() throws Exception {
        FileWriter fw = new FileWriter("test_cheese.csv");
        fw.write("id,milkType,property\n1,Cow,Raw\n2,Goat,Raw\n");
        fw.close();

        CheeseReader reader = new CheeseReader("test_cheese.csv");
        CheeseList list = reader.readCheeses();

        assertEquals(2, list.numberOfCheeses());
    }
}