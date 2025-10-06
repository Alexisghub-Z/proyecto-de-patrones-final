// src/main/java/org/example/patronesautomovil/model/composite/ComponenteFlota.java
package org.example.patronesautomovil.model.composite;

import java.util.UUID;

/**
 * Patrón COMPOSITE - Componente abstracto
 * Basado en la clase "Empresa" del libro de patrones
 * Representa tanto vehículos individuales como grupos de vehículos
 */
public abstract class ComponenteFlota {
    protected String id;
    protected String nombre;
    protected String clienteId;
    public static final double COSTE_UNITARIO_VEHICULO = 5.0;

    public ComponenteFlota(String nombre, String clienteId) {
        this.id = UUID.randomUUID().toString();
        this.nombre = nombre;
        this.clienteId = clienteId;
    }

    // Constructor para cargar desde BD
    public ComponenteFlota(String id, String nombre, String clienteId) {
        this.id = id;
        this.nombre = nombre;
        this.clienteId = clienteId;
    }

    /**
     * Calcula el coste de mantenimiento
     * $5 por vehículo (recursivo en grupos)
     */
    public abstract double calculaCosteMantenimiento();

    /**
     * Agrega un componente (vehículo o subgrupo)
     * Solo implementado en GrupoFlota
     */
    public abstract boolean agregaComponente(ComponenteFlota componente);

    /**
     * Elimina un componente
     */
    public abstract boolean eliminaComponente(String componenteId);

    /**
     * Cuenta total de vehículos (recursivo)
     */
    public abstract int contarVehiculos();

    /**
     * Calcula el valor total de todos los vehículos
     */
    public abstract double calcularValorTotal();

    /**
     * Obtiene tipo de componente para la BD
     */
    public abstract String getTipoComponente();

    /**
     * Representación detallada para TreeView
     */
    public abstract String toStringDetalle();

    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getClienteId() { return clienteId; }
    public void setClienteId(String clienteId) { this.clienteId = clienteId; }

    @Override
    public String toString() {
        return nombre;
    }
}