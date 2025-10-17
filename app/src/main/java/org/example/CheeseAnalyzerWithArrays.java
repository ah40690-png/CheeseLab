package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;


public class CheeseAnalyzerWithArrays {
    public static void main(String[] args) {
        List<String[]> records = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("cheese_data.csv"))) {
            String line;
            br.readLine(); 
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                records.add(values);
            }

            String output = "Number of cheese records: " + records.size();

            try (FileOutputStream outputStream = new FileOutputStream("output.txt")) {
                outputStream.write(output.getBytes());
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

