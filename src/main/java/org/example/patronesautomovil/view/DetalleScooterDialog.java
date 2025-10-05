// src/main/java/org/example/patronesautomovil/view/DetalleScooterDialog.java
package org.example.patronesautomovil.view;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import org.example.patronesautomovil.model.*;

public class DetalleScooterDialog extends Dialog<Void> {
    private Scooter scooter;

    public DetalleScooterDialog(Scooter scooter) {
        this.scooter = scooter;
        inicializarDialogo();
    }

    private void inicializarDialogo() {
        setTitle("Detalles del Scooter");
        setHeaderText("🛴 " + scooter.getMarca() + " " + scooter.getModelo());
        initModality(Modality.APPLICATION_MODAL);

        // Contenedor principal
        VBox contenedor = new VBox(20);
        contenedor.setPadding(new Insets(20));
        contenedor.setPrefWidth(600);

        // Header con tipo de energía
        HBox header = new HBox();
        header.setStyle(String.format(
                "-fx-background-color: %s; " +
                        "-fx-padding: 15; " +
                        "-fx-background-radius: 10;",
                obtenerColorPorTipoEnergia()
        ));

        Label lblTipo = new Label("SCOOTER " + scooter.getTipoEnergia().toString() + " - " +
                scooter.getEstado().getDescripcion());
        lblTipo.setStyle("-fx-text-fill: white; " +
                "-fx-font-size: 18px; " +
                "-fx-font-weight: bold;");
        header.getChildren().add(lblTipo);

        // Grid con información general
        GridPane gridGeneral = new GridPane();
        gridGeneral.setHgap(15);
        gridGeneral.setVgap(12);
        gridGeneral.setPadding(new Insets(15));
        gridGeneral.setStyle("-fx-background-color: #f8f9fa; -fx-background-radius: 10;");

        int row = 0;
        agregarCampo(gridGeneral, row++, "🆔 ID:", scooter.getId().substring(0, 8) + "...");
        agregarCampo(gridGeneral, row++, "🏢 Marca:", scooter.getMarca());
        agregarCampo(gridGeneral, row++, "🛴 Modelo:", scooter.getModelo());
        agregarCampo(gridGeneral, row++, "📅 Año:", String.valueOf(scooter.getAño()));
        agregarCampo(gridGeneral, row++, "🎨 Color:", scooter.getColor());
        agregarCampo(gridGeneral, row++, "⚡ Potencia:", scooter.getPotencia() + " CV");
        agregarCampo(gridGeneral, row++, "🛣️ Kilometraje:", String.format("%,d km", scooter.getKilometraje()));
        agregarCampo(gridGeneral, row++, "💰 Precio:", String.format("$%,.2f", scooter.getPrecio()));
        agregarCampo(gridGeneral, row++, "📊 Estado:", scooter.getEstado().getDescripcion());
        agregarCampo(gridGeneral, row++, "📆 Fecha Registro:", scooter.getFechaRegistro().toString());

        // Separator
        Separator separator = new Separator();

        // Información específica según tipo
        VBox infoEspecifica = crearInfoEspecifica();

        // Información de consumo
        GridPane gridConsumo = new GridPane();
        gridConsumo.setHgap(15);
        gridConsumo.setVgap(12);
        gridConsumo.setPadding(new Insets(15));
        gridConsumo.setStyle("-fx-background-color: #e8f5e9; -fx-background-radius: 10;");

        agregarCampo(gridConsumo, 0, "⛽ Consumo Estimado:",
                String.format("%.2f %s", scooter.calcularConsumo(),
                        scooter.getTipoEnergia() == TipoEnergia.ELECTRICIDAD ? "kWh/100km" : "L/100km"));

        contenedor.getChildren().addAll(
                header,
                new Label("📋 Información General"),
                gridGeneral,
                separator,
                infoEspecifica,
                new Separator(),
                new Label("🔍 Información Técnica"),
                gridConsumo
        );

        getDialogPane().setContent(contenedor);
        getDialogPane().getButtonTypes().add(ButtonType.CLOSE);

        // Estilizar el diálogo
        getDialogPane().setStyle("-fx-background-color: white;");
    }

    private VBox crearInfoEspecifica() {
        VBox box = new VBox(10);
        box.setPadding(new Insets(0));

        Label titulo = new Label("⚙️ Especificaciones " + scooter.getTipoEnergia().getDescripcion());
        titulo.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(12);
        grid.setPadding(new Insets(15));
        grid.setStyle("-fx-background-color: #fff3e0; -fx-background-radius: 10;");

        int row = 0;

        if (scooter instanceof ScooterElectricidad se) {
            agregarCampo(grid, row++, "🔋 Capacidad Batería:", se.getCapacidadBateria() + " kWh");
            agregarCampo(grid, row++, "📏 Autonomía:", se.getAutonomia() + " km");
            agregarCampo(grid, row++, "⚡ Consumo Real:",
                    String.format("%.2f kWh/100km", se.calcularConsumo()));
            agregarCampo(grid, row++, "🔌 Tipo de Motor:", "Motor Eléctrico");
            agregarCampo(grid, row++, "🔋 Tiempo de Carga:", "Aprox. 4-6 horas (estimado)");

        } else if (scooter instanceof ScooterGasolina sg) {
            agregarCampo(grid, row++, "⛽ Capacidad Tanque:", sg.getCapacidadTanque() + " L");
            agregarCampo(grid, row++, "📊 Consumo Estimado:",
                    String.format("%.2f L/100km", sg.calcularConsumo()));
            agregarCampo(grid, row++, "🔧 Tipo de Motor:", "Motor de Combustión Interna");
            agregarCampo(grid, row++, "⛽ Tipo de Combustible:", "Gasolina sin plomo");
        }

        box.getChildren().addAll(titulo, grid);
        return box;
    }

    private void agregarCampo(GridPane grid, int row, String etiqueta, String valor) {
        Label lblEtiqueta = new Label(etiqueta);
        lblEtiqueta.setStyle("-fx-font-weight: bold; -fx-text-fill: #34495e;");

        Label lblValor = new Label(valor);
        lblValor.setStyle("-fx-text-fill: #2c3e50;");

        grid.add(lblEtiqueta, 0, row);
        grid.add(lblValor, 1, row);
    }

    private String obtenerColorPorTipoEnergia() {
        return switch (scooter.getTipoEnergia()) {
            case ELECTRICIDAD -> "#9b59b6";
            case GASOLINA -> "#e67e22";
            default -> "#95a5a6";
        };
    }
}