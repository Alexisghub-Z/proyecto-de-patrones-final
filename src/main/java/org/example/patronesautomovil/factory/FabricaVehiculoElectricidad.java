// src/main/java/org/example/patronesautomovil/factory/FabricaVehiculoElectricidad.java
package org.example.patronesautomovil.factory;

import org.example.patronesautomovil.model.*;
import org.example.patronesautomovil.util.VehiculoException;

public class FabricaVehiculoElectricidad implements FabricaVehiculo {

    @Override
    public Automovil crearAutomovil(String modelo, String color, int potencia,
                                    double espacio, double precio, String marca,
                                    int año) throws VehiculoException {
        // Valores por defecto para vehículos eléctricos
        double capacidadBateria = potencia * 0.5; // kWh aproximado según potencia
        double autonomia = 400; // km de autonomía promedio

        return new AutomovilElectricidad(modelo, color, potencia, espacio,
                precio, marca, año, capacidadBateria, autonomia);
    }

    @Override
    public Scooter crearScooter(String modelo, String color, int potencia,
                                double precio, String marca, int año) throws VehiculoException {
        double capacidadBateria = potencia * 0.3;
        double autonomia = 80;

        return new ScooterElectricidad(modelo, color, potencia, precio,
                marca , año, capacidadBateria, autonomia);
    }
}