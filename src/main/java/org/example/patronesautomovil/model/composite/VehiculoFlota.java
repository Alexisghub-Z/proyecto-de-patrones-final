// src/main/java/org/example/patronesautomovil/model/composite/VehiculoFlota.java
package org.example.patronesautomovil.model.composite;

/**
 * Patrón COMPOSITE - Hoja (Leaf)
 * Basado en "EmpresaSinFilial" del libro
 * Representa un vehículo individual en la flota
 */
public class VehiculoFlota extends ComponenteFlota {
    private String vehiculoId;
    private String marca;
    private String modelo;
    private int año;
    private double precio;

    public VehiculoFlota(String nombre, String clienteId, String vehiculoId,
                         String marca, String modelo, int año, double precio) {
        super(nombre, clienteId);
        this.vehiculoId = vehiculoId;
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.precio = precio;
    }

    // Constructor para cargar desde BD
    public VehiculoFlota(String id, String nombre, String clienteId, String vehiculoId,
                         String marca, String modelo, int año, double precio) {
        super(id, nombre, clienteId);
        this.vehiculoId = vehiculoId;
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.precio = precio;
    }

    @Override
    public double calculaCosteMantenimiento() {
        // Una hoja (vehículo individual) cuesta $5
        return COSTE_UNITARIO_VEHICULO;
    }

    @Override
    public boolean agregaComponente(ComponenteFlota componente) {
        // Una hoja no puede tener componentes
        return false;
    }

    @Override
    public boolean eliminaComponente(String componenteId) {
        // Una hoja no tiene componentes que eliminar
        return false;
    }

    @Override
    public int contarVehiculos() {
        // Una hoja cuenta como 1 vehículo
        return 1;
    }

    @Override
    public double calcularValorTotal() {
        // El valor de una hoja es su precio
        return precio;
    }

    @Override
    public String getTipoComponente() {
        return "VEHICULO";
    }

    @Override
    public String toStringDetalle() {
        return String.format("🚗 %s | %s %s %d | $%,.2f | Mant: $%.2f",
                nombre, marca, modelo, año, precio, calculaCosteMantenimiento());
    }

    // Getters y Setters
    public String getVehiculoId() { return vehiculoId; }
    public void setVehiculoId(String vehiculoId) { this.vehiculoId = vehiculoId; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getAño() { return año; }
    public void setAño(int año) { this.año = año; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
}