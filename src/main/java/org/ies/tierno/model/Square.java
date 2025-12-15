package org.ies.tierno.model;

public class Square extends Shapes {
    private double side;

    public Square(String color, double side) {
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

    public double getSide() {
        return side;
    }

    public void setSide(double side) {
        this.side = side;
    }
}

