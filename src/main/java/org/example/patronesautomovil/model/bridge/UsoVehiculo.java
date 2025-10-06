// src/main/java/org/example/patronesautomovil/model/bridge/UsoVehiculo.java
package org.example.patronesautomovil.model.bridge;

public enum UsoVehiculo {
    PARTICULAR("Uso Particular", "🏠"),
    COMERCIAL("Comercial", "💼"),
    TAXI("Taxi/VTC", "🚕"),
    ALQUILER("Alquiler/Renting", "🔑");

    private final String descripcion;
    private final String icono;

    UsoVehiculo(String descripcion, String icono) {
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