// src/main/java/org/example/patronesautomovil/model/decorator/DecoradorVehiculo.java
package org.example.patronesautomovil.model.decorator;

import javafx.scene.layout.VBox;
import org.example.patronesautomovil.model.Automovil;

/**
 * Patrón DECORATOR - Decorador Abstracto
 * Mantiene una referencia al componente y delega la visualización
 */
public abstract class DecoradorVehiculo implements ComponenteGraficoVehiculo {
    protected ComponenteGraficoVehiculo componente;

    public DecoradorVehiculo(ComponenteGraficoVehiculo componente) {
        this.componente = componente;
    }

    @Override
    public VBox visualizar() {
        // Por defecto, delega al componente
        return componente.visualizar();
    }

    @Override
    public Automovil getVehiculo() {
        return componente.getVehiculo();
    }
}