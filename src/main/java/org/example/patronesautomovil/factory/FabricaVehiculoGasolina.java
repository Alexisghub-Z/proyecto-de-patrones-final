        package org.example.patronesautomovil.factory;

import org.example.patronesautomovil.model.*;
import org.example.patronesautomovil.util.VehiculoException;

public class FabricaVehiculoGasolina implements FabricaVehiculo {

    @Override
    public Automovil crearAutomovil(String modelo, String color, int potencia,
                                    double espacio, double precio, String marca,
                                    int año) throws VehiculoException {
        // Valores por defecto para vehículos a gasolina
        double capacidadTanque = 50; // litros
        int numeroCilindros = potencia < 100 ? 4 : (potencia < 200 ? 6 : 8);

        return new AutomovilGasolina(modelo, color, potencia, espacio,
                precio, marca, año, capacidadTanque, numeroCilindros);
    }

    @Override
    public Scooter crearScooter(String modelo, String color, int potencia,
                                double precio, String marca, int año) throws VehiculoException {
        double capacidadTanque = 8; // litros para scooter

        return new ScooterGasolina(modelo, color, potencia, precio,
                marca, año, capacidadTanque);
    }
}