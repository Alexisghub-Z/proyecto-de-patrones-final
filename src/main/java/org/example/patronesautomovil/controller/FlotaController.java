// src/main/java/org/example/patronesautomovil/controller/FlotaController.java
package org.example.patronesautomovil.controller;

import org.example.patronesautomovil.database.FlotaDAO;
import org.example.patronesautomovil.model.composite.*;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class FlotaController {
    private FlotaDAO flotaDAO;

    public FlotaController() throws SQLException {
        this.flotaDAO = new FlotaDAO();
    }

    /**
     * Crea un nuevo grupo de flota
     */
    public GrupoFlota crearGrupoFlota(String nombre, String clienteId, String padreId)
            throws SQLException {
        GrupoFlota grupo = new GrupoFlota(nombre, clienteId);

        if (flotaDAO.guardarComponente(grupo, padreId)) {
            return grupo;
        }

        return null;
    }

    /**
     * Agrega un vehículo a una flota
     */
    public VehiculoFlota agregarVehiculoAFlota(String nombre, String clienteId,
                                               String vehiculoId, String marca,
                                               String modelo, int año, double precio,
                                               String padreId) throws SQLException {
        VehiculoFlota vehiculo = new VehiculoFlota(nombre, clienteId, vehiculoId,
                marca, modelo, año, precio);

        if (flotaDAO.guardarComponente(vehiculo, padreId)) {
            return vehiculo;
        }

        return null;
    }

    /**
     * Obtiene todas las flotas raíz de un cliente
     */
    public List<ComponenteFlota> obtenerFlotasCliente(String clienteId) throws SQLException {
        return flotaDAO.cargarFlotasCliente(clienteId);
    }

    /**
     * Obtiene un componente específico con toda su jerarquía
     */
    public ComponenteFlota obtenerComponente(String componenteId) throws SQLException {
        return flotaDAO.obtenerComponentePorId(componenteId);
    }

    /**
     * Elimina un componente y todos sus hijos
     */
    public boolean eliminarComponente(String componenteId) throws SQLException {
        return flotaDAO.eliminarComponente(componenteId);
    }

    /**
     * Renombra un componente
     */
    public boolean renombrarComponente(String componenteId, String nuevoNombre)
            throws SQLException {
        return flotaDAO.actualizarNombre(componenteId, nuevoNombre);
    }

    /**
     * Mueve un componente a otro grupo
     */
    public boolean moverComponente(String componenteId, String nuevoPadreId)
            throws SQLException {
        return flotaDAO.moverComponente(componenteId, nuevoPadreId);
    }

    /**
     * Obtiene estadísticas completas de flotas
     */
    public Map<String, Object> obtenerEstadisticas(String clienteId) throws SQLException {
        return flotaDAO.obtenerEstadisticasCliente(clienteId);
    }

    /**
     * Calcula el costo total de mantenimiento para un cliente
     * Usa el patrón Composite para cálculo recursivo
     */
    public double calcularCostoMantenimientoTotal(String clienteId) throws SQLException {
        List<ComponenteFlota> flotas = obtenerFlotasCliente(clienteId);
        double costoTotal = 0.0;

        for (ComponenteFlota flota : flotas) {
            costoTotal += flota.calculaCosteMantenimiento();
        }

        return costoTotal;
    }
}