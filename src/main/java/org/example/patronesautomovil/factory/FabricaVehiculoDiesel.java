// src/main/java/org/example/patronesautomovil/factory/FabricaVehiculoDiesel.java
package org.example.patronesautomovil.factory;

import org.example.patronesautomovil.model.*;
import org.example.patronesautomovil.util.VehiculoException;

public class FabricaVehiculoDiesel implements FabricaVehiculo {

    @Override
    public Automovil crearAutomovil(String modelo, String color, int potencia,
                                    double espacio, double precio, String marca,
                                    int año) throws VehiculoException {
        double capacidadTanque = 60; // litros (diésel suele tener más capacidad)
        int numeroCilindros = potencia < 120 ? 4 : 6;
        boolean tieneTurbo = potencia > 150; // Turbo si tiene más de 150 CV

        return new AutomovilDiesel(modelo, color, potencia, espacio,
                precio, marca, año, capacidadTanque,
                numeroCilindros, tieneTurbo);
    }

    @Override
    public Scooter crearScooter(String modelo, String color, int potencia,
                                double precio, String marca, int año) throws VehiculoException {
        // Los scooters diésel son raros, pero por completitud del patrón
        // Creamos uno a gasolina como alternativa
        double capacidadTanque = 8;
        return new ScooterGasolina(modelo, color, potencia, precio,
                marca, año, capacidadTanque);
    }
}