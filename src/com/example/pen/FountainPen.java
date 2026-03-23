package com.example.pen;

public class FountainPen extends BasePen {
    private InkCartridge cartridge;
    private final Nib nib;

    public FountainPen(String brand, String name, Nib nib, InkCartridge cartridge) {
        super(brand, name);
        this.nib = nib;
        this.cartridge = cartridge;
    }

    @Override
    public void write() {
        System.out.println("Using " + brand + " " + name + " (Fountain Pen) with " + nib.getType() + " nib:");
        System.out.println("Writing smoothly and effortlessly, ink flows beautifully.");
    }

    @Override
    public Color getColor() {
        return cartridge.getInk().getColor();
    }

    public void changeCartridge(InkCartridge newCartridge) {
        if (!newCartridge.isReplaceable()) {
            throw new IllegalArgumentException("This cartridge is not replaceable.");
        }
        System.out.println("Ink Cartridge swapped in Fountain Pen. New color: " + newCartridge.getInk().getColor());
        this.cartridge = newCartridge;
    }

    public InkCartridge getCartridge() {
        return cartridge;
    }

    public Nib getNib() {
        return nib;
    }
}
