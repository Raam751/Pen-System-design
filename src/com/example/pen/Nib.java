package com.example.pen;

public class Nib {
    private final double radius;
    private final NibType type;

    public Nib(double radius, NibType type) {
        this.radius = radius;
        this.type = type;
    }

    public double getRadius() {
        return radius;
    }

    public NibType getType() {
        return type;
    }

    @Override
    public String toString() {
        return "Nib{radius=" + radius + ", type=" + type + "}";
    }
}
