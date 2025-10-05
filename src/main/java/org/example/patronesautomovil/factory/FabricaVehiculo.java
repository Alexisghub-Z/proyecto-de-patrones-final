// src/main/java/org/example/patronesautomovil/factory/FabricaVehiculo.java
package org.example.patronesautomovil.factory;

import org.example.patronesautomovil.model.Automovil;
import org.example.patronesautomovil.model.Scooter;
import org.example.patronesautomovil.util.VehiculoException;

public interface FabricaVehiculo {

    Automovil crearAutomovil(String modelo, String color, int potencia,
                             double espacio, double precio, String marca,
                             int año) throws VehiculoException;

    Scooter crearScooter(String modelo, String color, int potencia,
                         double precio, String marca, int año) throws VehiculoException;
}