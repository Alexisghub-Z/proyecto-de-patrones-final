// src/main/java/org/example/patronesautomovil/model/decorator/ComponenteGraficoVehiculo.java
package org.example.patronesautomovil.model.decorator;

import javafx.scene.layout.VBox;
import org.example.patronesautomovil.model.Automovil;

/**
 * Patrón DECORATOR - Componente
 * Interfaz común para componentes gráficos de vehículos
 */
public interface ComponenteGraficoVehiculo {
    /**
     * Genera la visualización del componente
     * @return VBox con el contenido visual
     */
    VBox visualizar();

    /**
     * Obtiene el vehículo asociado
     * @return Automóvil
     */
    Automovil getVehiculo();
}