package org.example;

import java.io.BufferedReader;
import java.io.FileReader;


public class CheeseReader {
    private String filename;
    private CheeseParser parser = new CheeseParser();
    private CheeseRowCleaner cleaner = new CheeseRowCleaner();

    public CheeseReader(String inputFilename) {
        this.filename = inputFilename;
    }

    public CheeseList readCheeses() {
        CheeseList list = new CheeseList();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            reader.readLine();
            while ((line = reader.readLine()) != null) {
                String cleaned = cleaner.clean(line);
                Cheese cheese = parser.parse(cleaned);
                if (cheese != null) {
                    list.addCheese(cheese);
                }
            }
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return list;
    }
}