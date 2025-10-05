// src/main/java/org/example/patronesautomovil/model/EstadoVehiculo.java
package org.example.patronesautomovil.model;

public enum EstadoVehiculo {
    DISPONIBLE("Disponible", "#27ae60"),
    RESERVADO("Reservado", "#f39c12"),
    VENDIDO("Vendido", "#e74c3c"),
    EN_MANTENIMIENTO("En Mantenimiento", "#95a5a6");

    private final String descripcion;
    private final String color;

    EstadoVehiculo(String descripcion, String color) {
        this.descripcion = descripcion;
        this.color = color;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getColor() {
        return color;
    }
}
