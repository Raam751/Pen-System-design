package com.example.pen;

public class InkCartridge {
    private final Ink ink;
    private final boolean isReplaceable;

    public InkCartridge(Ink ink, boolean isReplaceable) {
        this.ink = ink;
        this.isReplaceable = isReplaceable;
    }

    public Ink getInk() {
        return ink;
    }

    public boolean isReplaceable() {
        return isReplaceable;
    }

    @Override
    public String toString() {
        return "InkCartridge{ink=" + ink + "}";
    }
}
