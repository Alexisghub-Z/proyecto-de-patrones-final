// src/main/java/org/example/patronesautomovil/model/AutomovilGasolina.java
package org.example.patronesautomovil.model;

import org.example.patronesautomovil.util.VehiculoException;

public class AutomovilGasolina extends Automovil {
    private double capacidadTanque; // en litros
    private int numeroCilindros;

    public AutomovilGasolina(String modelo, String color, int potencia,
                             double espacio, double precio, String marca,
                             int año, double capacidadTanque, int numeroCilindros)
            throws VehiculoException {
        super(modelo, color, potencia, espacio, precio, marca, año);
        this.tipoEnergia = TipoEnergia.GASOLINA;
        this.capacidadTanque = capacidadTanque;
        this.numeroCilindros = numeroCilindros;
    }

    @Override
    public void mostrarCaracteristicas() {
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("        AUTOMÓVIL A GASOLINA");
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("ID:                 " + id.substring(0, 8));
        System.out.println("Marca:              " + marca);
        System.out.println("Modelo:             " + modelo);
        System.out.println("Año:                " + año);
        System.out.println("Color:              " + color);
        System.out.println("Potencia:           " + potencia + " CV");
        System.out.println("Espacio:            " + espacio + " m³");
        System.out.println("Capacidad tanque:   " + capacidadTanque + " L");
        System.out.println("Número cilindros:   " + numeroCilindros);
        System.out.println("Precio:             $" + String.format("%,.2f", precio));
        System.out.println("Estado:             " + estado.getDescripcion());
        System.out.println("Consumo estimado:   " + String.format("%.2f", calcularConsumo()) + " L/100km");
        System.out.println("═══════════════════════════════════════════════════════");
    }

    @Override
    public double calcularConsumo() {
        return 4 + (potencia / 25.0);
    }

    @Override
    public String obtenerTipoMotor() {
        return "Motor Gasolina " + numeroCilindros + " cilindros - " + potencia + " CV";
    }

    public double getCapacidadTanque() { return capacidadTanque; }
    public int getNumeroCilindros() { return numeroCilindros; }
}