package org.ies.tierno.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public abstract class Shape {
    protected String color;

    public abstract double area();

    public abstract void showInfo();
}
