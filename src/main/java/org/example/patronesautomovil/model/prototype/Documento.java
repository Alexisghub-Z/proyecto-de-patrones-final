package org.example.patronesautomovil.model.prototype;

import java.util.UUID;

/**
 * Clase abstracta Documento - Patrón Prototype
 * Implementa Cloneable para permitir duplicación de documentos
 */
public abstract class Documento implements Cloneable {
    protected String id;
    protected String contenido;
    protected TipoDocumento tipoDocumento;

    public Documento(TipoDocumento tipo) {
        this.id = UUID.randomUUID().toString();
        this.contenido = "";
        this.tipoDocumento = tipo;
    }

    /**
     * Método duplica - Patrón Prototype
     * Clona el documento creando una nueva instancia
     */
    public Documento duplica() {
        try {
            Documento clon = (Documento) this.clone();
            clon.id = UUID.randomUUID().toString(); // Nuevo ID para el clon
            return clon;
        } catch (CloneNotSupportedException e) {
            System.err.println("Error al clonar documento: " + e.getMessage());
            return null;
        }
    }

    /**
     * Rellena el documento con información
     */
    public void rellena(String informacion) {
        this.contenido = informacion;
    }

    public abstract void visualiza();
    public abstract void imprime();
    public abstract String generarContenido(String clienteNombre, String vehiculoInfo, double importe);

    // Getters y Setters
    public String getId() { return id; }
    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }
    public TipoDocumento getTipoDocumento() { return tipoDocumento; }
}
