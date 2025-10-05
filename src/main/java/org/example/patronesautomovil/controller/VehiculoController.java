// src/main/java/org/example/patronesautomovil/controller/VehiculoController.java
package org.example.patronesautomovil.controller;

import org.example.patronesautomovil.database.DatabaseConnection;
import org.example.patronesautomovil.database.VehiculoDAO;
import org.example.patronesautomovil.factory.*;
import org.example.patronesautomovil.model.*;
import org.example.patronesautomovil.util.VehiculoException;

import java.sql.SQLException;
import java.util.List;

public class VehiculoController {
    private VehiculoDAO vehiculoDAO;

    public VehiculoController() throws SQLException {
        this.vehiculoDAO = new VehiculoDAO();
    }

    // Crear vehículo usando el patrón Abstract Factory
    public Automovil crearAutomovil(TipoEnergia tipoEnergia, String modelo, String color,
                                    int potencia, double espacio, double precio,
                                    String marca, int año) throws VehiculoException {
        FabricaVehiculo fabrica = obtenerFabrica(tipoEnergia);
        return fabrica.crearAutomovil(modelo, color, potencia, espacio, precio, marca, año);
    }

    public Scooter crearScooter(TipoEnergia tipoEnergia, String modelo, String color,
                                int potencia, double precio, String marca,
                                int año) throws VehiculoException {
        FabricaVehiculo fabrica = obtenerFabrica(tipoEnergia);
        return fabrica.crearScooter(modelo, color, potencia, precio, marca, año);
    }

    // Obtener la fábrica según el tipo de energía
    private FabricaVehiculo obtenerFabrica(TipoEnergia tipoEnergia) {
        return switch (tipoEnergia) {
            case ELECTRICIDAD -> new FabricaVehiculoElectricidad();
            case GASOLINA -> new FabricaVehiculoGasolina();
            case DIESEL -> new FabricaVehiculoDiesel();
            case HIBRIDO -> new FabricaVehiculoHibrido();
        };
    }

    // Guardar vehículo en la base de datos
    public boolean guardarAutomovil(Automovil automovil) throws SQLException {
        return vehiculoDAO.guardarAutomovil(automovil);
    }

    // Obtener todos los vehículos
    public List<Automovil> obtenerTodosLosVehiculos() throws SQLException, VehiculoException {
        return vehiculoDAO.obtenerTodosLosAutomoviles();
    }

    // Buscar por tipo de energía
    public List<Automovil> buscarPorTipoEnergia(TipoEnergia tipoEnergia) throws SQLException, VehiculoException {
        return vehiculoDAO.buscarPorTipoEnergia(tipoEnergia);
    }

    // Buscar por rango de precio
    public List<Automovil> buscarPorRangoPrecio(double min, double max) throws SQLException, VehiculoException {
        return vehiculoDAO.buscarPorRangoPrecio(min, max);
    }

    // Buscar por marca/modelo
    public List<Automovil> buscarPorMarcaModelo(String marca, String modelo) throws SQLException, VehiculoException {
        return vehiculoDAO.buscarPorMarcaModelo(marca, modelo);
    }

    // Actualizar estado
    public boolean actualizarEstado(String id, EstadoVehiculo estado) throws SQLException {
        return vehiculoDAO.actualizarEstado(id, estado);
    }

    // Eliminar vehículo
    public boolean eliminarVehiculo(String id) throws SQLException {
        return vehiculoDAO.eliminarVehiculo(id);
    }

    // Cerrar conexión
    public void cerrarConexion() {
        try {
            DatabaseConnection.getInstance().closeConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Agregar a VehiculoController.java

    // Guardar scooter
    public boolean guardarScooter(Scooter scooter) throws SQLException {
        return vehiculoDAO.guardarScooter(scooter);
    }

    // Obtener todos los scooters
    public List<Scooter> obtenerTodosLosScooters() throws SQLException, VehiculoException {
        return vehiculoDAO.obtenerTodosLosScooters();
    }

    // Obtener TODOS los vehículos (Autos + Scooters)
    public List<Object> obtenerTodosLosVehiculosMixtos() throws SQLException, VehiculoException {
        return vehiculoDAO.obtenerTodosLosVehiculos();
    }
}