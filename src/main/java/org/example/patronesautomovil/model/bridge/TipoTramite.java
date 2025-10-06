// src/main/java/org/example/patronesautomovil/model/bridge/TipoTramite.java
package org.example.patronesautomovil.model.bridge;

public enum TipoTramite {
    PRIMERA_MATRICULACION("Primera Matriculación", "📝"),
    TRANSFERENCIA("Transferencia de Propiedad", "🔄"),
    DUPLICADO("Duplicado de Documentos", "📋");

    private final String descripcion;
    private final String icono;

    TipoTramite(String descripcion, String icono) {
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