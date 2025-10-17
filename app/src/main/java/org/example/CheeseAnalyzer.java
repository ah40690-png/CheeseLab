package org.example;


public class CheeseAnalyzer {
    public static void main(String[] args) {
        CheeseReader reader = new CheeseReader("cheese_data.csv");
        CheeseList list = reader.readCheeses();

        StringBuilder output = new StringBuilder();
        output.append("Total cheeses: ").append(list.numberOfCheeses()).append("\n");
        output.append("Pasteurized cheeses: ").append(list.countByProperty("pasteurized")).append("\n");
        output.append("Raw milk cheeses: ").append(list.countByProperty("raw")).append("\n");

        CheeseWriter writer = new CheeseWriter("output.txt");
        writer.writeData(output.toString());

        System.out.println("Analysis complete. Results written to output.txt");
    }
}