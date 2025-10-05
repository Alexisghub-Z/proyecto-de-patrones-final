// src/main/java/org/example/patronesautomovil/model/AutomovilDiesel.java
package org.example.patronesautomovil.model;

import org.example.patronesautomovil.util.VehiculoException;

public class AutomovilDiesel extends Automovil {
    private double capacidadTanque;
    private int numeroCilindros;
    private boolean tieneTurbo;

    public AutomovilDiesel(String modelo, String color, int potencia,
                           double espacio, double precio, String marca,
                           int año, double capacidadTanque, int numeroCilindros,
                           boolean tieneTurbo) throws VehiculoException {
        super(modelo, color, potencia, espacio, precio, marca, año);
        this.tipoEnergia = TipoEnergia.DIESEL;
        this.capacidadTanque = capacidadTanque;
        this.numeroCilindros = numeroCilindros;
        this.tieneTurbo = tieneTurbo;
    }

    @Override
    public void mostrarCaracteristicas() {
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("        AUTOMÓVIL DIÉSEL");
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
        System.out.println("Turbo:              " + (tieneTurbo ? "Sí" : "No"));
        System.out.println("Precio:             $" + String.format("%,.2f", precio));
        System.out.println("Estado:             " + estado.getDescripcion());
        System.out.println("Consumo estimado:   " + String.format("%.2f", calcularConsumo()) + " L/100km");
        System.out.println("═══════════════════════════════════════════════════════");
    }

    @Override
    public double calcularConsumo() {
        double consumoBase = 3 + (potencia / 30.0);
        return tieneTurbo ? consumoBase * 1.1 : consumoBase;
    }

    @Override
    public String obtenerTipoMotor() {
        String turbo = tieneTurbo ? " Turbo" : "";
        return "Motor Diésel" + turbo + " " + numeroCilindros + " cilindros - " + potencia + " CV";
    }

    public double getCapacidadTanque() { return capacidadTanque; }
    public int getNumeroCilindros() { return numeroCilindros; }
    public boolean isTieneTurbo() { return tieneTurbo; }
}