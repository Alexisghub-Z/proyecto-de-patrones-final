// src/main/java/org/example/patronesautomovil/model/AutomovilHibrido.java
package org.example.patronesautomovil.model;

import org.example.patronesautomovil.util.VehiculoException;

public class AutomovilHibrido extends Automovil {
    private double capacidadBateria;
    private double capacidadTanque;
    private double autonomiaElectrica;

    public AutomovilHibrido(String modelo, String color, int potencia,
                            double espacio, double precio, String marca,
                            int año, double capacidadBateria, double capacidadTanque,
                            double autonomiaElectrica) throws VehiculoException {
        super(modelo, color, potencia, espacio, precio, marca, año);
        this.tipoEnergia = TipoEnergia.HIBRIDO;
        this.capacidadBateria = capacidadBateria;
        this.capacidadTanque = capacidadTanque;
        this.autonomiaElectrica = autonomiaElectrica;
    }

    @Override
    public void mostrarCaracteristicas() {
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("        AUTOMÓVIL HÍBRIDO");
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("ID:                      " + id.substring(0, 8));
        System.out.println("Marca:                   " + marca);
        System.out.println("Modelo:                  " + modelo);
        System.out.println("Año:                     " + año);
        System.out.println("Color:                   " + color);
        System.out.println("Potencia:                " + potencia + " CV");
        System.out.println("Espacio:                 " + espacio + " m³");
        System.out.println("Capacidad batería:       " + capacidadBateria + " kWh");
        System.out.println("Capacidad tanque:        " + capacidadTanque + " L");
        System.out.println("Autonomía eléctrica:     " + autonomiaElectrica + " km");
        System.out.println("Precio:                  $" + String.format("%,.2f", precio));
        System.out.println("Estado:                  " + estado.getDescripcion());
        System.out.println("Consumo mixto estimado:  " + String.format("%.2f", calcularConsumo()) + " L/100km");
        System.out.println("═══════════════════════════════════════════════════════");
    }

    @Override
    public double calcularConsumo() {
        return 2.5 + (potencia / 40.0);
    }

    @Override
    public String obtenerTipoMotor() {
        return "Motor Híbrido (Gasolina + Eléctrico) - " + potencia + " CV";
    }

    public double getCapacidadBateria() { return capacidadBateria; }
    public double getCapacidadTanque() { return capacidadTanque; }
    public double getAutonomiaElectrica() { return autonomiaElectrica; }
}