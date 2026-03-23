package com.example.pen;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Pen System Demo ===\n");

        // 1. Create pens using Factory
        BallPen ballPen = PenFactory.createStandardBallPen("Cello", "Gripper", Color.BLUE);
        GelPen gelPen = PenFactory.createStandardGelPen("Pilot", "G2", Color.BLACK);
        FountainPen fountainPen = PenFactory.createStandardFountainPen("Parker", "Vector", Color.BLUE);
        Marker marker = PenFactory.createStandardMarker("Expo", "Chisel", Color.RED, MarkerType.WHITEBOARD);

        List<Pen> myPens = new ArrayList<>();
        myPens.add(ballPen);
        myPens.add(gelPen);
        myPens.add(fountainPen);
        myPens.add(marker);

        // 2. Demonstrate Polymorphic Writing (Strategy Pattern in action)
        System.out.println("--- Writing Strategies ---");
        for (Pen pen : myPens) {
            System.out.println("Color: " + pen.getColor());
            pen.write();
            System.out.println();
        }

        // 3. Changing Refill / Cartridge
        System.out.println("--- Refilling ---");
        
        // Ball Pen swap
        System.out.println("Current Ball Pen Color: " + ballPen.getColor());
        Ink redInk = new Ink(Color.RED, 20);
        Nib fineNib = new Nib(0.5, NibType.FINE);
        Refill redRefill = new Refill(redInk, fineNib, true);
        ballPen.setRefill(redRefill);
        System.out.println("New Ball Pen Color: " + ballPen.getColor());

        System.out.println();

        // Fountain Pen swap
        System.out.println("Current Fountain Pen Color: " + fountainPen.getColor());
        Ink greenInk = new Ink(Color.GREEN, 5);
        InkCartridge greenCartridge = new InkCartridge(greenInk, true);
        fountainPen.changeCartridge(greenCartridge);
        System.out.println("New Fountain Pen Color: " + fountainPen.getColor());
    }
}
