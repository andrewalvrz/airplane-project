package com.oop.airplane.models;

public class FirstClassSeat extends Seat {
    public FirstClassSeat(String seatNumber) {
        super(seatNumber);
    }

    @Override
    public double getPrice() {
        return 450.00;
    }

    @Override
    public String getType() {
        return "First Class";
    }
}