package org.ies.tierno.model;

public abstract class Shapes {
    protected String color;

    public Shapes(String color) {
        this.color = color;
    }

    public abstract double area();

    public abstract void showInfo();
}
