module com.oop.airplane {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;

    opens com.oop.airplane to javafx.fxml;
    opens com.oop.airplane.controllers to javafx.fxml;
    exports com.oop.airplane;
    exports com.oop.airplane.controllers;
}