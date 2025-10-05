// src/main/java/org/example/patronesautomovil/model/AutomovilElectricidad.java
package org.example.patronesautomovil.model;

import org.example.patronesautomovil.util.VehiculoException;

public class AutomovilElectricidad extends Automovil {
    private double capacidadBateria; // en kWh
    private double autonomia; // en km

    public AutomovilElectricidad(String modelo, String color, int potencia,
                                 double espacio, double precio, String marca,
                                 int año, double capacidadBateria, double autonomia)
            throws VehiculoException {
        super(modelo, color, potencia, espacio, precio, marca, año);
        this.tipoEnergia = TipoEnergia.ELECTRICIDAD;
        this.capacidadBateria = capacidadBateria;
        this.autonomia = autonomia;
    }

    @Override
    public void mostrarCaracteristicas() {
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("        AUTOMÓVIL ELÉCTRICO");
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("ID:                 " + id.substring(0, 8));
        System.out.println("Marca:              " + marca);
        System.out.println("Modelo:             " + modelo);
        System.out.println("Año:                " + año);
        System.out.println("Color:              " + color);
        System.out.println("Potencia:           " + potencia + " CV");
        System.out.println("Espacio:            " + espacio + " m³");
        System.out.println("Capacidad batería:  " + capacidadBateria + " kWh");
        System.out.println("Autonomía:          " + autonomia + " km");
        System.out.println("Precio:             $" + String.format("%,.2f", precio));
        System.out.println("Estado:             " + estado.getDescripcion());
        System.out.println("Consumo estimado:   " + String.format("%.2f", calcularConsumo()) + " kWh/100km");
        System.out.println("═══════════════════════════════════════════════════════");
    }

    @Override
    public double calcularConsumo() {
        return (capacidadBateria / autonomia) * 100;
    }

    @Override
    public String obtenerTipoMotor() {
        return "Motor Eléctrico " + potencia + " CV";
    }

    public double getCapacidadBateria() { return capacidadBateria; }
    public double getAutonomia() { return autonomia; }
}