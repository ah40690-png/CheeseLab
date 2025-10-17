package org.example;

import java.io.FileOutputStream;


public class CheeseWriter {
    private String filename;

    public CheeseWriter(String outputFilename) {
        this.filename = outputFilename;
    }

    public void writeData(String text) {
        try (FileOutputStream outputStream = new FileOutputStream(filename)) {
            byte[] data = text.getBytes();
            outputStream.write(data);
        } catch (Exception e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}