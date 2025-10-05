// src/main/java/org/example/patronesautomovil/view/ScooterCard.java
package org.example.patronesautomovil.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import org.example.patronesautomovil.controller.VehiculoController;
import org.example.patronesautomovil.model.*;

public class ScooterCard extends VBox {
    private Scooter scooter;
    private VehiculoController controller;
    private Runnable onActualizar;

    public ScooterCard(Scooter scooter, VehiculoController controller) {
        this.scooter = scooter;
        this.controller = controller;
        inicializarCard();
    }

    private void inicializarCard() {
        this.setPrefSize(350, 420);
        this.setMaxSize(350, 420);
        this.setStyle("-fx-background-color: white; " +
                "-fx-background-radius: 15; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 15, 0, 0, 5); " +
                "-fx-cursor: hand;");
        this.setPadding(new Insets(0));

        // Efecto hover
        this.setOnMouseEntered(e ->
                this.setStyle(this.getStyle() + "-fx-scale-x: 1.02; -fx-scale-y: 1.02;")
        );
        this.setOnMouseExited(e ->
                this.setStyle(this.getStyle().replace("-fx-scale-x: 1.02; -fx-scale-y: 1.02;", ""))
        );

        HBox header = crearHeader();
        Pane imagenScooter = crearImagenScooter();
        VBox infoBox = crearInfoBox();
        HBox botonesBox = crearBotones();

        this.getChildren().addAll(header, imagenScooter, infoBox, botonesBox);
    }

    private HBox crearHeader() {
        HBox header = new HBox();
        header.setPadding(new Insets(15));
        header.setAlignment(Pos.CENTER);
        header.setStyle(String.format("-fx-background-color: %s; " +
                        "-fx-background-radius: 15 15 0 0;",
                obtenerColorPorTipoEnergia()));

        Label lblTipoEnergia = new Label("🛴 SCOOTER " + scooter.getTipoEnergia().getIcono());
        lblTipoEnergia.setStyle("-fx-text-fill: white; " +
                "-fx-font-size: 16px; " +
                "-fx-font-weight: bold;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label lblEstado = new Label(scooter.getEstado().getDescripcion());
        lblEstado.setStyle("-fx-text-fill: white; " +
                "-fx-font-size: 12px; " +
                "-fx-background-color: rgba(255,255,255,0.3); " +
                "-fx-padding: 5 10; " +
                "-fx-background-radius: 15;");

        header.getChildren().addAll(lblTipoEnergia, spacer, lblEstado);
        return header;
    }

    private Pane crearImagenScooter() {
        StackPane imagenPane = new StackPane();
        imagenPane.setPrefHeight(160);
        imagenPane.setStyle(String.format(
                "-fx-background-color: linear-gradient(to bottom right, %s, %s);",
                obtenerColorPorTipoEnergia(),
                obtenerColorPorTipoEnergia()
        ));

        Label iconoScooter = new Label("🛴");
        iconoScooter.setStyle("-fx-font-size: 70px; -fx-opacity: 0.3;");

        imagenPane.getChildren().add(iconoScooter);
        return imagenPane;
    }

    private VBox crearInfoBox() {
        VBox infoBox = new VBox(10);
        infoBox.setPadding(new Insets(20, 15, 15, 15));

        Label lblMarcaModelo = new Label(scooter.getMarca() + " " + scooter.getModelo());
        lblMarcaModelo.setStyle("-fx-font-size: 18px; " +
                "-fx-font-weight: bold; " +
                "-fx-text-fill: #2c3e50;");
        lblMarcaModelo.setWrapText(true);

        Label lblAño = new Label("Año: " + scooter.getAño());
        lblAño.setStyle("-fx-font-size: 14px; -fx-text-fill: #7f8c8d;");

        HBox detallesBox = new HBox(15);
        detallesBox.setAlignment(Pos.CENTER_LEFT);

        Label lblPotencia = new Label("⚡ " + scooter.getPotencia() + " CV");
        lblPotencia.setStyle("-fx-font-size: 13px; " +
                "-fx-text-fill: #34495e; " +
                "-fx-background-color: #ecf0f1; " +
                "-fx-padding: 5 10; " +
                "-fx-background-radius: 5;");

        Label lblColor = new Label("🎨 " + scooter.getColor());
        lblColor.setStyle("-fx-font-size: 13px; " +
                "-fx-text-fill: #34495e; " +
                "-fx-background-color: #ecf0f1; " +
                "-fx-padding: 5 10; " +
                "-fx-background-radius: 5;");

        detallesBox.getChildren().addAll(lblPotencia, lblColor);

        Label lblInfoEspecifica = new Label(obtenerInfoEspecifica());
        lblInfoEspecifica.setStyle("-fx-font-size: 12px; -fx-text-fill: #95a5a6;");
        lblInfoEspecifica.setWrapText(true);

        Label lblPrecio = new Label(String.format("$%,.2f", scooter.getPrecio()));
        lblPrecio.setStyle("-fx-font-size: 24px; " +
                "-fx-font-weight: bold; " +
                "-fx-text-fill: #27ae60;");

        infoBox.getChildren().addAll(lblMarcaModelo, lblAño, detallesBox, lblInfoEspecifica, lblPrecio);
        return infoBox;
    }

    private HBox crearBotones() {
        HBox botonesBox = new HBox(10);
        botonesBox.setPadding(new Insets(0, 15, 15, 15));
        botonesBox.setAlignment(Pos.CENTER);

        Button btnVer = new Button("👁️ Ver Detalles");
        btnVer.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(btnVer, Priority.ALWAYS);
        estilizarBoton(btnVer, "#3498db");
        btnVer.setOnAction(e -> verDetalles());

        Button btnEliminar = new Button("🗑️");
        estilizarBoton(btnEliminar, "#e74c3c");
        btnEliminar.setOnAction(e -> eliminarScooter());

        botonesBox.getChildren().addAll(btnVer, btnEliminar);
        return botonesBox;
    }

    private String obtenerColorPorTipoEnergia() {
        return switch (scooter.getTipoEnergia()) {
            case ELECTRICIDAD -> "#9b59b6";
            case GASOLINA -> "#e67e22";
            default -> "#95a5a6";
        };
    }

    private String obtenerInfoEspecifica() {
        if (scooter instanceof ScooterElectricidad se) {
            return String.format("🔋 Batería: %.1f kWh | Autonomía: %.0f km",
                    se.getCapacidadBateria(), se.getAutonomia());
        } else if (scooter instanceof ScooterGasolina sg) {
            return String.format("⛽ Tanque: %.1f L", sg.getCapacidadTanque());
        }
        return "";
    }

    private void estilizarBoton(Button boton, String color) {
        boton.setStyle(String.format(
                "-fx-background-color: %s; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 13px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-padding: 10 15; " +
                        "-fx-background-radius: 8; " +
                        "-fx-cursor: hand;", color
        ));

        boton.setOnMouseEntered(e -> boton.setOpacity(0.8));
        boton.setOnMouseExited(e -> boton.setOpacity(1.0));
    }

    private void verDetalles() {
        DetalleScooterDialog dialogo = new DetalleScooterDialog(scooter);
        dialogo.showAndWait();
    }

    private void eliminarScooter() {
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar Eliminación");
        confirmacion.setHeaderText("¿Está seguro de eliminar este scooter?");
        confirmacion.setContentText(scooter.getMarca() + " " + scooter.getModelo());

        confirmacion.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    boolean eliminado = controller.eliminarVehiculo(scooter.getId());
                    if (eliminado) {
                        mostrarExito("Scooter eliminado correctamente");
                        if (onActualizar != null) {
                            onActualizar.run();
                        }
                    }
                } catch (Exception ex) {
                    mostrarError("Error", "Error al eliminar: " + ex.getMessage());
                }
            }
        });
    }

    private void mostrarExito(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Éxito");
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void mostrarError(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    public void setOnActualizar(Runnable onActualizar) {
        this.onActualizar = onActualizar;
    }
}