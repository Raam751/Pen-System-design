package com.example.pen;

public class BallPen extends BasePen implements Refillable {
    private Refill refill;

    public BallPen(String brand, String name, Refill refill) {
        super(brand, name);
        this.refill = refill;
    }

    @Override
    public void write() {
        System.out.println("Using " + brand + " " + name + " (Ball Pen):");
        System.out.println("Writing requires some pressure, standard ballpoint feel.");
    }

    @Override
    public Color getColor() {
        return refill.getInk().getColor();
    }

    @Override
    public Refill getRefill() {
        return refill;
    }

    @Override
    public void setRefill(Refill refill) {
        if (!refill.isReplaceable()) {
            throw new IllegalArgumentException("This refill is not replaceable.");
        }
        System.out.println("Refill swapped in Ball Pen to color: " + refill.getInk().getColor());
        this.refill = refill;
    }

    @Override
    public boolean canRefill() {
        return true;
    }
}
