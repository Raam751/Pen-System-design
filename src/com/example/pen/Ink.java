package com.example.pen;

public class Ink {
    private final Color color;
    private final int density;

    public Ink(Color color, int density) {
        this.color = color;
        this.density = density;
    }

    public Color getColor() {
        return color;
    }

    public int getDensity() {
        return density;
    }

    @Override
    public String toString() {
        return "Ink{color=" + color + ", density=" + density + "}";
    }
}
