// src/main/java/org/example/patronesautomovil/model/ScooterElectricidad.java
package org.example.patronesautomovil.model;

import org.example.patronesautomovil.util.VehiculoException;

public class ScooterElectricidad extends Scooter {
    private double capacidadBateria;
    private double autonomia;

    public ScooterElectricidad(String modelo, String color, int potencia,
                               double precio, String marca, int año,
                               double capacidadBateria, double autonomia)
            throws VehiculoException {
        super(modelo, color, potencia, precio, marca, año);
        this.tipoEnergia = TipoEnergia.ELECTRICIDAD;
        this.capacidadBateria = capacidadBateria;
        this.autonomia = autonomia;
    }

    @Override
    public void mostrarCaracteristicas() {
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("        SCOOTER ELÉCTRICO");
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("ID:                 " + id.substring(0, 8));
        System.out.println("Marca:              " + marca);
        System.out.println("Modelo:             " + modelo);
        System.out.println("Año:                " + año);
        System.out.println("Color:              " + color);
        System.out.println("Potencia:           " + potencia + " CV");
        System.out.println("Capacidad batería:  " + capacidadBateria + " kWh");
        System.out.println("Autonomía:          " + autonomia + " km");
        System.out.println("Precio:             $" + String.format("%,.2f", precio));
        System.out.println("Estado:             " + estado.getDescripcion());
        System.out.println("═══════════════════════════════════════════════════════");
    }

    @Override
    public double calcularConsumo() {
        return (capacidadBateria / autonomia) * 100;
    }

    public double getCapacidadBateria() { return capacidadBateria; }
    public double getAutonomia() { return autonomia; }
}