package org.ies.tierno.model;

public class Square extends Shape {
    private double side;

    public Square(String color) {
        super(color);
        this.side = side;
    }

    @Override
    public void showInfo() {
        System.out.println("Figura : Cuadrado");
        System.out.println("Color: " + color);
        System.out.println("Area: " + side);

    }

    @Override
    public double area() {
        return side * side;
    }
}

