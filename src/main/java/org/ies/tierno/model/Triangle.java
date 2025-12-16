package org.ies.tierno.model;

import lombok.Data;

@Data
public class Triangle extends Shape {
    private double base;
    private double height;

    public Triangle(String color, double base, double height) {
        super(color);
        this.base = base;
        this.height = height;
    }

    @Override
    public double area() {
        return base * base;
    }

    @Override
    public void showInfo() {
        System.out.println("Triángulo " + color + " de base " + base + " y altura " + height);
    }
}


