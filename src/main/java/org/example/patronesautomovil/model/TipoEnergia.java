// src/main/java/org/example/patronesautomovil/model/TipoEnergia.java
package org.example.patronesautomovil.model;

public enum TipoEnergia {
    ELECTRICIDAD("Eléctrico", "⚡"),
    GASOLINA("Gasolina", "⛽"),
    DIESEL("Diésel", "🛢️"),
    HIBRIDO("Híbrido", "🔋");

    private final String descripcion;
    private final String icono;

    TipoEnergia(String descripcion, String icono) {
        this.descripcion = descripcion;
        this.icono = icono;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getIcono() {
        return icono;
    }

    @Override
    public String toString() {
        return icono + " " + descripcion;
    }
}