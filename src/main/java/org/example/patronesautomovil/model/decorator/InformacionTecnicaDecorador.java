// src/main/java/org/example/patronesautomovil/model/decorator/InformacionTecnicaDecorador.java
package org.example.patronesautomovil.model.decorator;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import org.example.patronesautomovil.model.*;

/**
 * Patrón DECORATOR - Decorador Concreto
 * Agrega información técnica detallada al componente
 */
public class InformacionTecnicaDecorador extends DecoradorVehiculo {

    public InformacionTecnicaDecorador(ComponenteGraficoVehiculo componente) {
        super(componente);
    }

    @Override
    public VBox visualizar() {
        // Obtener la visualización base
        VBox vistaBase = super.visualizar();

        // Agregar sección de información técnica
        VBox infoTecnica = crearSeccionInfoTecnica();

        vistaBase.getChildren().add(infoTecnica);
        vistaBase.setPrefHeight(vistaBase.getPrefHeight() + 150);
        vistaBase.setMaxHeight(vistaBase.getMaxHeight() + 150);

        return vistaBase;
    }

    private VBox crearSeccionInfoTecnica() {
        VBox seccion = new VBox(10);
        seccion.setPadding(new Insets(0, 15, 15, 15));

        Separator separator = new Separator();

        Label lblTitulo = new Label("⚙️ Especificaciones Técnicas");
        lblTitulo.setStyle("-fx-font-size: 13px; " +
                "-fx-font-weight: bold; " +
                "-fx-text-fill: #2c3e50;");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(8);
        grid.setPadding(new Insets(10));
        grid.setStyle("-fx-background-color: #f8f9fa; " +
                "-fx-background-radius: 10;");

        Automovil vehiculo = getVehiculo();
        int row = 0;

        if (vehiculo instanceof AutomovilElectricidad ae) {
            agregarEspecificacion(grid, row++, "🔋 Batería:", ae.getCapacidadBateria() + " kWh");
            agregarEspecificacion(grid, row++, "📏 Autonomía:", ae.getAutonomia() + " km");
            agregarEspecificacion(grid, row++, "⚡ Consumo:", String.format("%.2f kWh/100km", ae.calcularConsumo()));

        } else if (vehiculo instanceof AutomovilGasolina ag) {
            agregarEspecificacion(grid, row++, "⛽ Tanque:", ag.getCapacidadTanque() + " L");
            agregarEspecificacion(grid, row++, "🔩 Cilindros:", String.valueOf(ag.getNumeroCilindros()));
            agregarEspecificacion(grid, row++, "📊 Consumo:", String.format("%.2f L/100km", ag.calcularConsumo()));

        } else if (vehiculo instanceof AutomovilDiesel ad) {
            agregarEspecificacion(grid, row++, "🛢️ Tanque:", ad.getCapacidadTanque() + " L");
            agregarEspecificacion(grid, row++, "🔩 Cilindros:", String.valueOf(ad.getNumeroCilindros()));
            agregarEspecificacion(grid, row++, "💨 Turbo:", ad.isTieneTurbo() ? "Sí ✓" : "No ✗");
            agregarEspecificacion(grid, row++, "📊 Consumo:", String.format("%.2f L/100km", ad.calcularConsumo()));

        } else if (vehiculo instanceof AutomovilHibrido ah) {
            agregarEspecificacion(grid, row++, "🔋 Batería:", ah.getCapacidadBateria() + " kWh");
            agregarEspecificacion(grid, row++, "⛽ Tanque:", ah.getCapacidadTanque() + " L");
            agregarEspecificacion(grid, row++, "📏 Autonomía Elec.:", ah.getAutonomiaElectrica() + " km");
        }

        seccion.getChildren().addAll(separator, lblTitulo, grid);
        return seccion;
    }

    private void agregarEspecificacion(GridPane grid, int row, String etiqueta, String valor) {
        Label lblEtiqueta = new Label(etiqueta);
        lblEtiqueta.setStyle("-fx-font-size: 11px; " +
                "-fx-font-weight: bold; " +
                "-fx-text-fill: #34495e;");

        Label lblValor = new Label(valor);
        lblValor.setStyle("-fx-font-size: 11px; " +
                "-fx-text-fill: #2c3e50;");

        grid.add(lblEtiqueta, 0, row);
        grid.add(lblValor, 1, row);
    }
}