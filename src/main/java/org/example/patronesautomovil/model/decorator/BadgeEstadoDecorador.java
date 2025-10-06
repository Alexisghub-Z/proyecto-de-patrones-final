// src/main/java/org/example/patronesautomovil/model/decorator/BadgeEstadoDecorador.java
package org.example.patronesautomovil.model.decorator;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import org.example.patronesautomovil.model.Automovil;

/**
 * Patrón DECORATOR - Decorador Concreto
 * Agrega badges destacados (NUEVO, OFERTA, etc.) al componente
 */
public class BadgeEstadoDecorador extends DecoradorVehiculo {

    public BadgeEstadoDecorador(ComponenteGraficoVehiculo componente) {
        super(componente);
    }

    @Override
    public VBox visualizar() {
        // Obtener la visualización base
        VBox vistaBase = super.visualizar();

        Automovil vehiculo = getVehiculo();

        // Envolver en StackPane para posicionar el badge
        StackPane wrapper = new StackPane();

        // Crear badge según características del vehículo
        Label badge = crearBadge(vehiculo);

        if (badge != null) {
            // Posicionar badge en esquina superior derecha
            StackPane.setAlignment(badge, Pos.TOP_RIGHT);
            StackPane.setMargin(badge, new Insets(25, 25, 0, 0));

            wrapper.getChildren().addAll(vistaBase, badge);

            // Crear nuevo VBox para mantener la estructura
            VBox resultado = new VBox();
            resultado.getChildren().add(wrapper);
            return resultado;
        }

        return vistaBase;
    }

    private Label crearBadge(Automovil vehiculo) {
        String texto = null;
        String color = null;

        // Determinar tipo de badge
        if (vehiculo.getAño() >= 2024) {
            texto = "NUEVO 2024";
            color = "#e74c3c";
        } else if (vehiculo.getPrecio() < 30000) {
            texto = "OFERTA";
            color = "#f39c12";
        } else if (vehiculo.getKilometraje() == 0) {
            texto = "0 KM";
            color = "#27ae60";
        } else if (vehiculo.getPrecio() > 80000) {
            texto = "PREMIUM";
            color = "#9b59b6";
        }

        if (texto == null) {
            return null;
        }

        Label badge = new Label(texto);
        badge.setStyle(String.format(
                "-fx-background-color: %s; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 11px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-padding: 8 15; " +
                        "-fx-background-radius: 20; " +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3); " +
                        "-fx-rotate: 15;",
                color
        ));

        return badge;
    }
}