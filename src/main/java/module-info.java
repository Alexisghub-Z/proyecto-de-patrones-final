module org.example.patronesautomovil {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires kernel;
    requires itextpdf;
    requires javafx.web;

    opens org.example.patronesautomovil to javafx.fxml;
    exports org.example.patronesautomovil;
    exports org.example.patronesautomovil.view;
    opens org.example.patronesautomovil.view to javafx.fxml;
    exports org.example.patronesautomovil.model;
    opens org.example.patronesautomovil.model to javafx.fxml;
    exports org.example.patronesautomovil.controller;
    opens org.example.patronesautomovil.controller to javafx.fxml;
    exports org.example.patronesautomovil.view.factorymethod;
    opens org.example.patronesautomovil.view.factorymethod to javafx.fxml;
    exports org.example.patronesautomovil.model.composite;
    exports org.example.patronesautomovil.view.composite;
    exports org.example.patronesautomovil.model.decorator;  // AGREGAR ESTA LÍNEA

}