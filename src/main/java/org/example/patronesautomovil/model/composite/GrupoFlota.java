// src/main/java/org/example/patronesautomovil/model/composite/GrupoFlota.java
package org.example.patronesautomovil.model.composite;

import java.util.ArrayList;
import java.util.List;

/**
 * Patrón COMPOSITE - Compuesto (Composite)
 * Basado en "EmpresaMadre" del libro
 * Representa un grupo que puede contener vehículos y/o subgrupos
 */
public class GrupoFlota extends ComponenteFlota {
    private List<ComponenteFlota> componentes;

    public GrupoFlota(String nombre, String clienteId) {
        super(nombre, clienteId);
        this.componentes = new ArrayList<>();
    }

    // Constructor para cargar desde BD
    public GrupoFlota(String id, String nombre, String clienteId) {
        super(id, nombre, clienteId);
        this.componentes = new ArrayList<>();
    }

    @Override
    public double calculaCosteMantenimiento() {
        // Implementación RECURSIVA como en el libro
        double coste = 0.0;
        for (ComponenteFlota componente : componentes) {
            coste += componente.calculaCosteMantenimiento();
        }
        return coste;
    }

    @Override
    public boolean agregaComponente(ComponenteFlota componente) {
        if (componente == null) return false;

        // Evitar ciclos: un grupo no puede contenerse a sí mismo
        if (componente.getId().equals(this.id)) return false;

        return componentes.add(componente);
    }

    @Override
    public boolean eliminaComponente(String componenteId) {
        return componentes.removeIf(c -> c.getId().equals(componenteId));
    }

    @Override
    public int contarVehiculos() {
        // Cuenta RECURSIVA de todos los vehículos
        int total = 0;
        for (ComponenteFlota componente : componentes) {
            total += componente.contarVehiculos();
        }
        return total;
    }

    @Override
    public double calcularValorTotal() {
        // Suma RECURSIVA del valor de todos los vehículos
        double total = 0.0;
        for (ComponenteFlota componente : componentes) {
            total += componente.calcularValorTotal();
        }
        return total;
    }

    @Override
    public String getTipoComponente() {
        return "GRUPO";
    }

    @Override
    public String toStringDetalle() {
        return String.format("📁 %s | %d vehículos | Valor: $%,.2f | Mant: $%.2f",
                nombre, contarVehiculos(), calcularValorTotal(), calculaCosteMantenimiento());
    }

    // Getters adicionales
    public List<ComponenteFlota> getComponentes() {
        return new ArrayList<>(componentes); // Retornar copia
    }

    public void setComponentes(List<ComponenteFlota> componentes) {
        this.componentes = new ArrayList<>(componentes);
    }

    public int getTotalComponentes() {
        return componentes.size();
    }
}