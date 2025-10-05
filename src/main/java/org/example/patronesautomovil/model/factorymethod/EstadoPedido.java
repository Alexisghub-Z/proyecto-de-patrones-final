package org.example.patronesautomovil.model.factorymethod;

public enum EstadoPedido {
    PENDIENTE("Pendiente", "⏳", "#f39c12"),
    VALIDADO("Validado", "✓", "#3498db"),
    PAGADO("Pagado", "✓✓", "#27ae60"),
    CANCELADO("Cancelado", "✗", "#e74c3c");

    private final String descripcion;
    private final String icono;
    private final String color;

    EstadoPedido(String descripcion, String icono, String color) {
        this.descripcion = descripcion;
        this.icono = icono;
        this.color = color;
    }

    public String getDescripcion() { return descripcion; }
    public String getIcono() { return icono; }
    public String getColor() { return color; }

    @Override
    public String toString() {
        return icono + " " + descripcion;
    }
}