package com.oop.airplane.models;

import java.util.ArrayList;
import java.util.List;

public class Flight {
    private final String flightNumber;
    private final String date;
    private final List<Seat> seats = new ArrayList<>();

    public Flight(String flightNumber, String date) {
        this.flightNumber = flightNumber;
        this.date = date;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getDate() {
        return date;
    }

    public void addSeat(Seat seat) {
        seats.add(seat);
    }

    public List<Seat> getSeats() {
        return seats;
    }

    public List<Seat> getAvailableSeats() {
        List<Seat> avail = new ArrayList<>();
        for (Seat s : seats) if (!s.isBooked()) avail.add(s);
        return avail;
    }

    public void bookSeat(Seat s, Passenger p) {
        if (s != null && !s.isBooked()) {
            s.book(p);
        }
    }

    public List<Passenger> getPassengers() {
        List<Passenger> list = new ArrayList<>();
        for (Seat s : seats) {
            if (s.isBooked() && s.getPassenger() != null) list.add(s.getPassenger());
        }
        return list;
    }

    @Override
    public String toString() {
        return flightNumber + " (" + date + ")";
    }
}