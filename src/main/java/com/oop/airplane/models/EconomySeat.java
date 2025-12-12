package com.oop.airplane.models;

public class EconomySeat extends Seat {
    public EconomySeat(String seatNumber) {
        super(seatNumber);
    }

    @Override
    public double getPrice() {
        return 150.00;
    }

    @Override
    public String getType() {
        return "Economy";
    }
}