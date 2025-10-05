package org.example.patronesautomovil.model.builder;


/**
 * Enum para los formatos de documentación disponibles
 */
public enum FormatoDocumento {
    HTML("HTML", "🌐", ".html"),
    PDF("PDF", "📄", ".pdf");

    private final String descripcion;
    private final String icono;
    private final String extension;

    FormatoDocumento(String descripcion, String icono, String extension) {
        this.descripcion = descripcion;
        this.icono = icono;
        this.extension = extension;
    }

    public String getDescripcion() { return descripcion; }
    public String getIcono() { return icono; }
    public String getExtension() { return extension; }

    @Override
    public String toString() {
        return icono + " " + descripcion;
    }
}