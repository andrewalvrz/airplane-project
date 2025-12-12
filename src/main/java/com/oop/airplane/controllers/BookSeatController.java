package com.oop.airplane.controllers;

import com.oop.airplane.Main;
import com.oop.airplane.models.Flight;
import com.oop.airplane.models.FlightRepository;
import com.oop.airplane.models.Passenger;
import com.oop.airplane.models.Seat;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class BookSeatController {
    @FXML private ComboBox<Flight> cbFlights;
    @FXML private GridPane seatGrid;
    @FXML private Button btnBack;
    @FXML private Label lblSelectedFlight;

    private Flight selectedFlight;

    @FXML
    public void initialize() {
        ObservableList<Flight> list = FlightRepository.getInstance().getFlights();
        cbFlights.setItems(list);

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

        cbFlights.valueProperty().addListener((obs, oldV, newV) -> {
            selectedFlight = newV;
            if (newV != null) {
                lblSelectedFlight.setText("Flight: " + newV.toString());
                renderSeatGrid();
            } else {
                lblSelectedFlight.setText("No flight selected");
                seatGrid.getChildren().clear();
            }
        });
    }

    private void renderSeatGrid() {
        seatGrid.getChildren().clear();
        if (selectedFlight == null) return;

        // dynamic layout: try to place seats in rows grouping by their seatNumber prefix (digits)
        // we'll create a simple layout: calculate max row number
        int maxRow = 1;
        for (Seat s : selectedFlight.getSeats()) {
            String sn = s.getSeatNumber();
            // extract leading number
            String digits = sn.replaceAll("\\D", "");
            try {
                int r = Integer.parseInt(digits);
                maxRow = Math.max(maxRow, r);
            } catch (Exception e) {}
        }

        // create mapping row -> seats sorted by seat letter
        for (int row = 1; row <= maxRow; row++) {
            int colIndex = 0;
            for (Seat s : selectedFlight.getSeats()) {
                if (s.getSeatNumber().startsWith(String.valueOf(row))) {
                    ToggleButton tb = new ToggleButton(s.getSeatNumber() + "\n" + s.getType());
                    tb.setPrefSize(90, 60);
                    if (s.isBooked()) {
                        tb.setStyle("-fx-base: #ff9a9a; -fx-background-color: #ff9a9a;");
                        tb.setDisable(true);
                    } else {
                        tb.setStyle("-fx-base: #d6ffd6; -fx-background-color: #d6ffd6;");
                    }
                    final Seat seatRef = s;
                    tb.setOnAction(evt -> {
                        if (!seatRef.isBooked()) {
                            // prompt for passenger info
                            Dialog<Passenger> dialog = new Dialog<>();
                            dialog.setTitle("Book Seat " + seatRef.getSeatNumber());
                            dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

                            GridPane grid = new GridPane();
                            grid.setHgap(10);
                            grid.setVgap(10);
                            grid.setPadding(new Insets(20, 150, 10, 10));

                            TextField nameField = new TextField();
                            nameField.setPromptText("Full name");
                            Spinner<Integer> ageSpinner = new Spinner<>(0, 120, 18);

                            grid.add(new Label("Name:"), 0, 0);
                            grid.add(nameField, 1, 0);
                            grid.add(new Label("Age:"), 0, 1);
                            grid.add(ageSpinner, 1, 1);

                            dialog.getDialogPane().setContent(grid);
                            dialog.setResultConverter(button -> {
                                if (button == ButtonType.OK) {
                                    String name = nameField.getText().trim();
                                    int age = ageSpinner.getValue();
                                    if (name.isEmpty()) {
                                        return null;
                                    }
                                    return new Passenger(name, age);
                                }
                                return null;
                            });

                            dialog.showAndWait().ifPresent(passenger -> {
                                selectedFlight.bookSeat(seatRef, passenger);
                                // refresh the grid
                                renderSeatGrid();
                                Alert a = new Alert(Alert.AlertType.INFORMATION);
                                a.setTitle("Booked");
                                a.setHeaderText(null);
                                a.setContentText("Seat " + seatRef.getSeatNumber() + " booked for " + passenger.getName() + " ($" + seatRef.getPrice() + ")");
                                a.showAndWait();
                            });
                        }
                    });

                    seatGrid.add(tb, colIndex, row - 1);
                    colIndex++;
                }
            }
        }
    }

    @FXML
    private void goBack() throws Exception {
        Main.switchScene("views/home.fxml");
    }
}