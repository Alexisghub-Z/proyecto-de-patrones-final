// src/main/java/org/example/patronesautomovil/model/decorator/LogoMarcaDecorador.java
package org.example.patronesautomovil.model.decorator;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.example.patronesautomovil.model.Automovil;

/**
 * Patrón DECORATOR - Decorador Concreto
 * Agrega el logotipo de la marca al componente
 */
public class LogoMarcaDecorador extends DecoradorVehiculo {

    public LogoMarcaDecorador(ComponenteGraficoVehiculo componente) {
        super(componente);
    }

    @Override
    public VBox visualizar() {
        // Obtener la visualización base
        VBox vistaBase = super.visualizar();

        // Agregar logo de marca en la parte superior
        HBox logoBox = crearLogoMarca();

        // Insertar al principio (después del header si existe)
        if (vistaBase.getChildren().size() > 0) {
            vistaBase.getChildren().add(1, logoBox);
        } else {
            vistaBase.getChildren().add(logoBox);
        }

        return vistaBase;
    }

    private HBox crearLogoMarca() {
        HBox logoBox = new HBox();
        logoBox.setPadding(new Insets(10));
        logoBox.setAlignment(Pos.CENTER);
        logoBox.setStyle("-fx-background-color: rgba(255, 255, 255, 0.95);");

        Automovil vehiculo = getVehiculo();

        // Logo de la marca (usando texto estilizado)
        Label lblLogo = new Label(obtenerLogoMarca(vehiculo.getMarca()));
        lblLogo.setStyle("-fx-font-size: 24px; " +
                "-fx-font-weight: bold; " +
                "-fx-text-fill: #2c3e50; " +
                "-fx-background-color: white; " +
                "-fx-padding: 8 20; " +
                "-fx-background-radius: 20; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);");

        logoBox.getChildren().add(lblLogo);
        return logoBox;
    }

    private String obtenerLogoMarca(String marca) {
        // Logotipos estilizados por marca
        return switch (marca.toUpperCase()) {
            case "TESLA" -> "⚡ TESLA";
            case "FORD" -> "🏁 FORD";
            case "TOYOTA" -> "🔴 TOYOTA";
            case "AUDI" -> "◯◯◯◯ AUDI";
            case "BMW" -> "◉ BMW";
            case "CHEVROLET" -> "✚ CHEVROLET";
            case "MERCEDES" -> "★ MERCEDES";
            case "HONDA" -> "H HONDA";
            case "NISSAN" -> "◐ NISSAN";
            default -> "🚗 " + marca.toUpperCase();
        };
    }
}