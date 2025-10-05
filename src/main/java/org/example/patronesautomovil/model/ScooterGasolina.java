// src/main/java/org/example/patronesautomovil/model/ScooterGasolina.java
package org.example.patronesautomovil.model;

import org.example.patronesautomovil.util.VehiculoException;

public class ScooterGasolina extends Scooter {
    private double capacidadTanque;

    public ScooterGasolina(String modelo, String color, int potencia,
                           double precio, String marca, int año,
                           double capacidadTanque) throws VehiculoException {
        super(modelo, color, potencia, precio, marca, año);
        this.tipoEnergia = TipoEnergia.GASOLINA;
        this.capacidadTanque = capacidadTanque;
    }

    @Override
    public void mostrarCaracteristicas() {
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("        SCOOTER A GASOLINA");
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("ID:                 " + id.substring(0, 8));
        System.out.println("Marca:              " + marca);
        System.out.println("Modelo:             " + modelo);
        System.out.println("Año:                " + año);
        System.out.println("Color:              " + color);
        System.out.println("Potencia:           " + potencia + " CV");
        System.out.println("Capacidad tanque:   " + capacidadTanque + " L");
        System.out.println("Precio:             $" + String.format("%,.2f", precio));
        System.out.println("Estado:             " + estado.getDescripcion());
        System.out.println("═══════════════════════════════════════════════════════");
    }

    @Override
    public double calcularConsumo() {
        return 2.5 + (potencia / 15.0);
    }

    public double getCapacidadTanque() { return capacidadTanque; }
}