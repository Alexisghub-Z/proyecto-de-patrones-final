package org.example.patronesautomovil.model.prototype;


public enum TipoDocumento {
    ORDEN_PEDIDO("Orden de Pedido", "📄"),
    SOLICITUD_MATRICULACION("Solicitud de Matriculación", "📋"),
    CERTIFICADO_CESION("Certificado de Cesión", "📜"),
    FACTURA("Factura", "🧾");

    private final String descripcion;
    private final String icono;

    TipoDocumento(String descripcion, String icono) {
        this.descripcion = descripcion;
        this.icono = icono;
    }

    public String getDescripcion() { return descripcion; }
    public String getIcono() { return icono; }

    @Override
    public String toString() {
        return icono + " " + descripcion;
    }
}