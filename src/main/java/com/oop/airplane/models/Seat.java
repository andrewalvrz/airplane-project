package com.oop.airplane.models;

public abstract class Seat {
    protected String seatNumber;
    protected boolean booked = false;
    protected Passenger passenger = null;

    public Seat(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public boolean isBooked() {
        return booked;
    }

    public void book(Passenger p) {
        this.booked = true;
        this.passenger = p;
    }

    public void cancelBooking() {
        this.booked = false;
        this.passenger = null;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    /**
     * Gets the price of the seat.
     * 
     * @return The price of the seat
     */
    public abstract double getPrice();

    /**
     * Gets the type of the seat.
     * 
     * @return The type of the seat
     */
    public abstract String getType();
}