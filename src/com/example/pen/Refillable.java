package com.example.pen;

public interface Refillable {
    Refill getRefill();
    void setRefill(Refill refill);
    boolean canRefill();
}
