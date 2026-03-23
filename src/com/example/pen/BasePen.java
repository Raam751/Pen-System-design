package com.example.pen;

public abstract class BasePen implements Pen {
    protected final String brand;
    protected final String name;

    public BasePen(String brand, String name) {
        this.brand = brand;
        this.name = name;
    }

    @Override
    public String getBrand() {
        return brand;
    }

    @Override
    public String getName() {
        return name;
    }

    // write() and getColor() will be implemented by subclasses
}
