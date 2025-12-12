package com.oop.airplane.controllers;

import com.oop.airplane.Main;
import com.oop.airplane.models.EconomySeat;
import com.oop.airplane.models.FirstClassSeat;
import com.oop.airplane.models.Flight;
import com.oop.airplane.models.FlightRepository;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class AddFlightController {
    @FXML private TextField txtFlightNumber;
    @FXML private TextField txtDate;
    @FXML private Spinner<Integer> spnEconomy;
    @FXML private Spinner<Integer> spnFirstClass;
    @FXML private Button btnCreate;
    @FXML private Button btnBack;

    @FXML
    public void initialize() {
        spnEconomy.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 200, 10));
        spnFirstClass.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 50, 2));
    }

    @FXML
    private void createFlight() {
        String num = txtFlightNumber.getText().trim();
        String date = txtDate.getText().trim();
        int econ = spnEconomy.getValue();
        int first = spnFirstClass.getValue();

        if (num.isEmpty() || date.isEmpty()) {
            showAlert("Validation", "Flight number and date are required.");
            return;
        }

        Flight f = new Flight(num, date);
        // create seat numbers: row/seat style e.g., 1A, 1B ... first-class front
        int row = 1;
        char seatChar = 'A';
        // First class seats first: rows 1-? each row 4 seats (A-D)
        int createdFirst = 0;
        while (createdFirst < first) {
            for (char c = 'A'; c <= 'D' && createdFirst < first; c++) {
                f.addSeat(new FirstClassSeat(row + "" + c));
                createdFirst++;
            }
            row++;
        }
        // Economy seats: 6 per row A-F
        int createdEcon = 0;
        while (createdEcon < econ) {
            for (char c = 'A'; c <= 'F' && createdEcon < econ; c++) {
                f.addSeat(new EconomySeat(row + "" + c));
                createdEcon++;
            }
            row++;
        }

        FlightRepository.getInstance().addFlight(f);
        showAlert("Success", "Flight " + num + " created with " + (first + econ) + " seats.");
        // clear form
        txtFlightNumber.clear();
        txtDate.clear();
        spnEconomy.getValueFactory().setValue(10);
        spnFirstClass.getValueFactory().setValue(2);
    }

    @FXML
    private void goBack() throws Exception {
        Main.switchScene("views/home.fxml");
    }

    private void showAlert(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}