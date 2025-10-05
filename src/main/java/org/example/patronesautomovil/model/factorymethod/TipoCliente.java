package org.example.patronesautomovil.model.factorymethod;

public enum TipoCliente {
    CONTADO("Contado", "💵"),
    CREDITO("Crédito", "💳"),
    EMPRESA("Empresa", "🏢");

    private final String descripcion;
    private final String icono;

    TipoCliente(String descripcion, String icono) {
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
