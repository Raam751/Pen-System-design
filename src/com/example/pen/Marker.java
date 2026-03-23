package com.example.pen;

public class Marker extends BasePen {
    private final Ink ink;
    private final MarkerType markerType;

    public Marker(String brand, String name, Ink ink, MarkerType markerType) {
        super(brand, name);
        this.ink = ink;
        this.markerType = markerType;
    }

    @Override
    public void write() {
        System.out.println("Using " + brand + " " + name + " (" + markerType + " Marker):");
        System.out.println("Writing with a thick, bold stroke.");
    }

    @Override
    public Color getColor() {
        return ink.getColor();
    }

    public MarkerType getMarkerType() {
        return markerType;
    }
}
