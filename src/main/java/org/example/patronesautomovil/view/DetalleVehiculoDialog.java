// src/main/java/org/example/patronesautomovil/view/DetalleVehiculoDialog.java
package org.example.patronesautomovil.view;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import org.example.patronesautomovil.model.*;

public class DetalleVehiculoDialog extends Dialog<Void> {
    private Automovil automovil;

    public DetalleVehiculoDialog(Automovil automovil) {
        this.automovil = automovil;
        inicializarDialogo();
    }

    private void inicializarDialogo() {
        setTitle("Detalles del Vehículo");
        setHeaderText(automovil.getMarca() + " " + automovil.getModelo());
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

        Label lblTipo = new Label(automovil.getTipoEnergia().toString() + " - " +
                automovil.getEstado().getDescripcion());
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
        agregarCampo(gridGeneral, row++, "🆔 ID:", automovil.getId().substring(0, 8) + "...");
        agregarCampo(gridGeneral, row++, "🏢 Marca:", automovil.getMarca());
        agregarCampo(gridGeneral, row++, "🚗 Modelo:", automovil.getModelo());
        agregarCampo(gridGeneral, row++, "📅 Año:", String.valueOf(automovil.getAño()));
        agregarCampo(gridGeneral, row++, "🎨 Color:", automovil.getColor());
        agregarCampo(gridGeneral, row++, "⚡ Potencia:", automovil.getPotencia() + " CV");
        agregarCampo(gridGeneral, row++, "📦 Espacio:", automovil.getEspacio() + " m³");
        agregarCampo(gridGeneral, row++, "🛣️ Kilometraje:", String.format("%,d km", automovil.getKilometraje()));
        agregarCampo(gridGeneral, row++, "💰 Precio:", String.format("$%,.2f", automovil.getPrecio()));
        agregarCampo(gridGeneral, row++, "📊 Estado:", automovil.getEstado().getDescripcion());
        agregarCampo(gridGeneral, row++, "📆 Fecha Registro:", automovil.getFechaRegistro().toString());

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

        agregarCampo(gridConsumo, 0, "🔧 Tipo de Motor:", automovil.obtenerTipoMotor());
        agregarCampo(gridConsumo, 1, "⛽ Consumo Estimado:",
                String.format("%.2f %s", automovil.calcularConsumo(),
                        automovil.getTipoEnergia() == TipoEnergia.ELECTRICIDAD ? "kWh/100km" : "L/100km"));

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

        Label titulo = new Label("⚙️ Especificaciones " + automovil.getTipoEnergia().getDescripcion());
        titulo.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(12);
        grid.setPadding(new Insets(15));
        grid.setStyle("-fx-background-color: #fff3e0; -fx-background-radius: 10;");

        int row = 0;

        if (automovil instanceof AutomovilElectricidad ae) {
            agregarCampo(grid, row++, "🔋 Capacidad Batería:", ae.getCapacidadBateria() + " kWh");
            agregarCampo(grid, row++, "📏 Autonomía:", ae.getAutonomia() + " km");
            agregarCampo(grid, row++, "⚡ Consumo Real:",
                    String.format("%.2f kWh/100km", ae.calcularConsumo()));

        } else if (automovil instanceof AutomovilGasolina ag) {
            agregarCampo(grid, row++, "⛽ Capacidad Tanque:", ag.getCapacidadTanque() + " L");
            agregarCampo(grid, row++, "🔩 Número Cilindros:", String.valueOf(ag.getNumeroCilindros()));
            agregarCampo(grid, row++, "📊 Consumo Estimado:",
                    String.format("%.2f L/100km", ag.calcularConsumo()));

        } else if (automovil instanceof AutomovilDiesel ad) {
            agregarCampo(grid, row++, "🛢️ Capacidad Tanque:", ad.getCapacidadTanque() + " L");
            agregarCampo(grid, row++, "🔩 Número Cilindros:", String.valueOf(ad.getNumeroCilindros()));
            agregarCampo(grid, row++, "💨 Turbo:", ad.isTieneTurbo() ? "Sí ✓" : "No ✗");
            agregarCampo(grid, row++, "📊 Consumo Estimado:",
                    String.format("%.2f L/100km", ad.calcularConsumo()));

        } else if (automovil instanceof AutomovilHibrido ah) {
            agregarCampo(grid, row++, "🔋 Capacidad Batería:", ah.getCapacidadBateria() + " kWh");
            agregarCampo(grid, row++, "⛽ Capacidad Tanque:", ah.getCapacidadTanque() + " L");
            agregarCampo(grid, row++, "📏 Autonomía Eléctrica:", ah.getAutonomiaElectrica() + " km");
            agregarCampo(grid, row++, "📊 Consumo Mixto:",
                    String.format("%.2f L/100km", ah.calcularConsumo()));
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
        return switch (automovil.getTipoEnergia()) {
            case ELECTRICIDAD -> "#3498db";
            case GASOLINA -> "#e74c3c";
            case DIESEL -> "#34495e";
            case HIBRIDO -> "#27ae60";
        };
    }
}