// src/main/java/org/example/patronesautomovil/model/decorator/VistaVehiculoBase.java
package org.example.patronesautomovil.model.decorator;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import org.example.patronesautomovil.model.*;

/**
 * Patrón DECORATOR - Componente Concreto
 * Vista base de un vehículo sin decoraciones
 */
public class VistaVehiculoBase implements ComponenteGraficoVehiculo {
    protected Automovil automovil;

    public VistaVehiculoBase(Automovil automovil) {
        this.automovil = automovil;
    }

    @Override
    public VBox visualizar() {
        VBox card = new VBox(10);
        card.setPrefSize(350, 400);
        card.setMaxSize(350, 400);
        card.setStyle("-fx-background-color: white; " +
                "-fx-background-radius: 15; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 15, 0, 0, 5);");
        card.setPadding(new Insets(0));

        // Header con tipo de energía
        HBox header = crearHeader();

        // Imagen del vehículo
        Pane imagenVehiculo = crearImagenVehiculo();

        // Información básica
        VBox infoBox = crearInfoBasica();

        card.getChildren().addAll(header, imagenVehiculo, infoBox);

        return card;
    }

    private HBox crearHeader() {
        HBox header = new HBox();
        header.setPadding(new Insets(15));
        header.setAlignment(Pos.CENTER);
        header.setStyle(String.format("-fx-background-color: %s; " +
                        "-fx-background-radius: 15 15 0 0;",
                obtenerColorPorTipoEnergia()));

        Label lblTipoEnergia = new Label(automovil.getTipoEnergia().toString());
        lblTipoEnergia.setStyle("-fx-text-fill: white; " +
                "-fx-font-size: 16px; " +
                "-fx-font-weight: bold;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label lblEstado = new Label(automovil.getEstado().getDescripcion());
        lblEstado.setStyle("-fx-text-fill: white; " +
                "-fx-font-size: 12px; " +
                "-fx-background-color: rgba(255,255,255,0.3); " +
                "-fx-padding: 5 10; " +
                "-fx-background-radius: 15;");

        header.getChildren().addAll(lblTipoEnergia, spacer, lblEstado);
        return header;
    }

    private Pane crearImagenVehiculo() {
        StackPane imagenPane = new StackPane();
        imagenPane.setPrefHeight(180);
        imagenPane.setStyle(String.format(
                "-fx-background-color: linear-gradient(to bottom right, %s, %s);",
                obtenerColorPorTipoEnergia(),
                obtenerColorPorTipoEnergia()
        ));

        Label iconoVehiculo = new Label(obtenerIconoVehiculo());
        iconoVehiculo.setStyle("-fx-font-size: 80px; -fx-opacity: 0.3;");

        imagenPane.getChildren().add(iconoVehiculo);
        return imagenPane;
    }

    private VBox crearInfoBasica() {
        VBox infoBox = new VBox(10);
        infoBox.setPadding(new Insets(20, 15, 15, 15));

        // Marca y modelo
        Label lblMarcaModelo = new Label(automovil.getMarca() + " " + automovil.getModelo());
        lblMarcaModelo.setStyle("-fx-font-size: 20px; " +
                "-fx-font-weight: bold; " +
                "-fx-text-fill: #2c3e50;");
        lblMarcaModelo.setWrapText(true);

        // Año
        Label lblAño = new Label("Año: " + automovil.getAño());
        lblAño.setStyle("-fx-font-size: 14px; -fx-text-fill: #7f8c8d;");

        // Detalles básicos
        HBox detallesBox = new HBox(15);
        detallesBox.setAlignment(Pos.CENTER_LEFT);

        Label lblPotencia = new Label("⚡ " + automovil.getPotencia() + " CV");
        lblPotencia.setStyle("-fx-font-size: 13px; " +
                "-fx-text-fill: #34495e; " +
                "-fx-background-color: #ecf0f1; " +
                "-fx-padding: 5 10; " +
                "-fx-background-radius: 5;");

        Label lblColor = new Label("🎨 " + automovil.getColor());
        lblColor.setStyle("-fx-font-size: 13px; " +
                "-fx-text-fill: #34495e; " +
                "-fx-background-color: #ecf0f1; " +
                "-fx-padding: 5 10; " +
                "-fx-background-radius: 5;");

        detallesBox.getChildren().addAll(lblPotencia, lblColor);

        // Precio
        Label lblPrecio = new Label(String.format("$%,.2f", automovil.getPrecio()));
        lblPrecio.setStyle("-fx-font-size: 24px; " +
                "-fx-font-weight: bold; " +
                "-fx-text-fill: #27ae60;");

        infoBox.getChildren().addAll(lblMarcaModelo, lblAño, detallesBox, lblPrecio);
        return infoBox;
    }

    protected String obtenerColorPorTipoEnergia() {
        return switch (automovil.getTipoEnergia()) {
            case ELECTRICIDAD -> "#3498db";
            case GASOLINA -> "#e74c3c";
            case DIESEL -> "#34495e";
            case HIBRIDO -> "#27ae60";
        };
    }

    protected String obtenerIconoVehiculo() {
        return switch (automovil.getTipoEnergia()) {
            case ELECTRICIDAD -> "⚡🚗";
            case GASOLINA -> "⛽🚗";
            case DIESEL -> "🛢️🚗";
            case HIBRIDO -> "🔋🚗";
        };
    }

    @Override
    public Automovil getVehiculo() {
        return automovil;
    }
}