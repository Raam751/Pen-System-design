package com.example.pen;

public class GelPen extends BasePen implements Refillable {
    private Refill refill;

    public GelPen(String brand, String name, Refill refill) {
        super(brand, name);
        this.refill = refill;
    }

    @Override
    public void write() {
        System.out.println("Using " + brand + " " + name + " (Gel Pen):");
        System.out.println("Writing smoothly and effortlessly, ink flows beautifully.");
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
        System.out.println("Refill swapped in Gel Pen to color: " + refill.getInk().getColor());
        this.refill = refill;
    }

    @Override
    public boolean canRefill() {
        return true;
    }
}
