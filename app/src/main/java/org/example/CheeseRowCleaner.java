package org.example;


public class CheeseRowCleaner {
    public String clean(String line) {
        if (line == null) return "";
        return line.trim();
    }
}