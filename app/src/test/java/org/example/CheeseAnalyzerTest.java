package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.File;

class CheeseAnalyzerTest {

    @Test
    void testOutputFileCreation() {
        CheeseAnalyzer.main(new String[]{});
        File file = new File("output.txt");
        assertTrue(file.exists());
    }
}