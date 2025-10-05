// src/main/java/org/example/patronesautomovil/factory/FabricaVehiculoHibrido.java
package org.example.patronesautomovil.factory;

import org.example.patronesautomovil.model.*;
import org.example.patronesautomovil.util.VehiculoException;

public class FabricaVehiculoHibrido implements FabricaVehiculo {

    @Override
    public Automovil crearAutomovil(String modelo, String color, int potencia,
                                    double espacio, double precio, String marca,
                                    int año) throws VehiculoException {
        double capacidadBateria = potencia * 0.3;
        double capacidadTanque = 40; // Menor que gasolina puro
        double autonomiaElectrica = 50; // km en modo eléctrico

        return new AutomovilHibrido(modelo, color, potencia, espacio,
                precio, marca, año, capacidadBateria,
                capacidadTanque, autonomiaElectrica);
    }

    @Override
    public Scooter crearScooter(String modelo, String color, int potencia,
                                double precio, String marca, int año) throws VehiculoException {
        // Scooters híbridos son raros, creamos uno eléctrico
        double capacidadBateria = potencia * 0.3;
        double autonomia = 80;

        return new ScooterElectricidad(modelo, color, potencia, precio,
                marca, año, capacidadBateria, autonomia);
    }
}