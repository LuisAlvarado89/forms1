package org.ies.tierno.model;

import lombok.Data;

import java.awt.*;

@Data
public class Circle extends Shape {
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
        System.out.println("Círculo " + color + " de radio " + radius);
    }
}

