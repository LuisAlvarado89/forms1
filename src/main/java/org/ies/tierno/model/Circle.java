package org.ies.tierno.model;

public class Circle extends Shapes {
    public final static double PI = 3.1416d;

    private double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    public double area() {
        return PI * radius * radius;
    }

    @Override
    public void showInfo() {
        System.out.println("Circulo " + color + "de radio" + radius);
    }
}


