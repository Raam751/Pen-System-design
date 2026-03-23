package com.example.pen;

public class Refill {
    private final Ink ink;
    private final Nib nib;
    private final boolean isReplaceable;

    public Refill(Ink ink, Nib nib, boolean isReplaceable) {
        this.ink = ink;
        this.nib = nib;
        this.isReplaceable = isReplaceable;
    }

    public Ink getInk() {
        return ink;
    }

    public Nib getNib() {
        return nib;
    }

    public boolean isReplaceable() {
        return isReplaceable;
    }

    @Override
    public String toString() {
        return "Refill{ink=" + ink + ", nib=" + nib + "}";
    }
}
