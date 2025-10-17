package org.example;


public class CheeseParser {
    public Cheese parse(String line) {
        if (line == null || line.isEmpty()) {
            return null;
        }

        String[] parts = line.split(",");
        if (parts.length < 3) {
            return null; 
        }

        String id = parts[0].trim();
        String milkType = parts[1].trim();
        String property = parts[2].trim();

        return new Cheese(id, milkType, property);
    }
}