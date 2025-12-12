package com.oop.airplane.models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class FlightRepository {
    private static final FlightRepository INSTANCE = new FlightRepository();
    private final ObservableList<Flight> flights = FXCollections.observableArrayList();

    private FlightRepository() {}

    public static FlightRepository getInstance() {
        return INSTANCE;
    }

    public ObservableList<Flight> getFlights() {
        return flights;
    }

    public void addFlight(Flight f) {
        flights.add(f);
    }

    public Flight findByNumber(String number) {
        for (Flight f : flights) if (f.getFlightNumber().equals(number)) return f;
        return null;
    }
}