package com.oop.airplane.controllers;

import com.oop.airplane.Main;
import com.oop.airplane.models.Flight;
import com.oop.airplane.models.FlightRepository;
import com.oop.airplane.models.Passenger;
import com.oop.airplane.models.Seat;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ViewPassengersController {
    @FXML private ComboBox<Flight> cbFlights;
    @FXML private TableView<PassengerRow> tblPassengers;
    @FXML private TableColumn<PassengerRow, String> colName;
    @FXML private TableColumn<PassengerRow, Integer> colAge;
    @FXML private TableColumn<PassengerRow, String> colSeat;
    @FXML private TableColumn<PassengerRow, String> colType;
    @FXML private Button btnBack;

    @FXML
    public void initialize() {
        cbFlights.setItems(FlightRepository.getInstance().getFlights());
        cbFlights.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Flight item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.toString());
            }
        });
        cbFlights.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Flight item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.toString());
            }
        });

        colName.setCellValueFactory(c -> javafx.beans.binding.Bindings.createStringBinding(() -> c.getValue().name));
        colAge.setCellValueFactory(c -> javafx.beans.binding.Bindings.createIntegerBinding(() -> c.getValue().age).asObject());
        colSeat.setCellValueFactory(c -> javafx.beans.binding.Bindings.createStringBinding(() -> c.getValue().seat));
        colType.setCellValueFactory(c -> javafx.beans.binding.Bindings.createStringBinding(() -> c.getValue().type));

        cbFlights.valueProperty().addListener((obs, oldV, newV) -> {
            if (newV != null) loadPassengers(newV);
            else tblPassengers.setItems(FXCollections.observableArrayList());
        });
    }

    private void loadPassengers(Flight f) {
        ObservableList<PassengerRow> rows = FXCollections.observableArrayList();
        for (Seat s : f.getSeats()) {
            if (s.isBooked() && s.getPassenger() != null) {
                Passenger p = s.getPassenger();
                rows.add(new PassengerRow(p.getName(), p.getAge(), s.getSeatNumber(), s.getType()));
            }
        }
        tblPassengers.setItems(rows);
    }

    @FXML
    private void goBack() throws Exception {
        Main.switchScene("views/home.fxml");
    }

    public static class PassengerRow {
        public final String name;
        public final int age;
        public final String seat;
        public final String type;

        public PassengerRow(String name, int age, String seat, String type) {
            this.name = name;
            this.age = age;
            this.seat = seat;
            this.type = type;
        }
    }
}