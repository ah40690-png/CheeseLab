package org.example;


public class Cheese {
    private String id;
    private String milkType;
    private String property;

    public Cheese(String id, String milkType, String property) {
        this.id = id;
        this.milkType = milkType;
        this.property = property;
    }

    public String getId() {
        return id;
    }

    public String getMilkType() {
        return milkType;
    }

    public String getProperty() {
        return property;
    }

    @Override
    public String toString() {
        return id + " (" + milkType + ", " + property + ")";
    }
}