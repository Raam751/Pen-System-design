package com.example.pen;

/**
 * Factory class to create standard pens easily.
 */
public class PenFactory {

    public static BallPen createStandardBallPen(String brand, String name, Color color) {
        Ink ink = new Ink(color, 20); // dense ink for ball pen
        Nib nib = new Nib(0.5, NibType.FINE);
        Refill refill = new Refill(ink, nib, true);
        return new BallPen(brand, name, refill);
    }

    public static GelPen createStandardGelPen(String brand, String name, Color color) {
        Ink ink = new Ink(color, 10); // less dense ink for gel pen
        Nib nib = new Nib(0.7, NibType.MEDIUM);
        Refill refill = new Refill(ink, nib, true);
        return new GelPen(brand, name, refill);
    }

    public static FountainPen createStandardFountainPen(String brand, String name, Color color) {
        Ink ink = new Ink(color, 5); // very fluid ink
        InkCartridge cartridge = new InkCartridge(ink, true);
        Nib nib = new Nib(1.0, NibType.BROAD);
        return new FountainPen(brand, name, nib, cartridge);
    }

    public static Marker createStandardMarker(String brand, String name, Color color, MarkerType type) {
        Ink ink = new Ink(color, 30);
        return new Marker(brand, name, ink, type);
    }
}
