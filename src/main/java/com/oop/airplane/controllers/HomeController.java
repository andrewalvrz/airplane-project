package com.oop.airplane.controllers;

import com.oop.airplane.Main;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class HomeController {
    @FXML private Button btnAddFlight;
    @FXML private Button btnBookSeat;
    @FXML private Button btnViewPassengers;

    @FXML
    public void initialize() {
        // nothing special
    }

    @FXML
    private void goAddFlight() throws Exception {
        Main.switchScene("views/add_flight.fxml");
    }

    @FXML
    private void goBookSeat() throws Exception {
        Main.switchScene("views/book_seat.fxml");
    }

    @FXML
    private void goViewPassengers() throws Exception {
        Main.switchScene("views/view_passengers.fxml");
    }
}