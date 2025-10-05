// src/main/java/org/example/patronesautomovil/database/VehiculoDAO.java
package org.example.patronesautomovil.database;

import org.example.patronesautomovil.model.*;
import org.example.patronesautomovil.util.VehiculoException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehiculoDAO {
    private Connection connection;

    public VehiculoDAO() throws SQLException {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    // Guardar automóvil en la base de datos
    public boolean guardarAutomovil(Automovil automovil) throws SQLException {
        String sql = "INSERT INTO vehiculos (id, tipo_vehiculo, tipo_energia, marca, modelo, " +
                "año, color, potencia, espacio, precio, kilometraje, estado, " +
                "capacidad_bateria, autonomia, capacidad_tanque, numero_cilindros, " +
                "tiene_turbo, autonomia_electrica, imagen_url) " +  // ⬅️ AGREGAR imagen_url
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";  // ⬅️ Ahora son 19 parámetros

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, automovil.getId());
            stmt.setString(2, "AUTOMOVIL");
            stmt.setString(3, automovil.getTipoEnergia().name());
            stmt.setString(4, automovil.getMarca());
            stmt.setString(5, automovil.getModelo());
            stmt.setInt(6, automovil.getAño());
            stmt.setString(7, automovil.getColor());
            stmt.setInt(8, automovil.getPotencia());
            stmt.setDouble(9, automovil.getEspacio());
            stmt.setDouble(10, automovil.getPrecio());
            stmt.setInt(11, automovil.getKilometraje());
            stmt.setString(12, automovil.getEstado().name());

            // Campos específicos según el tipo
            if (automovil instanceof AutomovilElectricidad ae) {
                stmt.setDouble(13, ae.getCapacidadBateria());
                stmt.setDouble(14, ae.getAutonomia());
                stmt.setNull(15, Types.DOUBLE);
                stmt.setNull(16, Types.INTEGER);
                stmt.setNull(17, Types.BOOLEAN);
                stmt.setNull(18, Types.DOUBLE);
            } else if (automovil instanceof AutomovilGasolina ag) {
                stmt.setNull(13, Types.DOUBLE);
                stmt.setNull(14, Types.DOUBLE);
                stmt.setDouble(15, ag.getCapacidadTanque());
                stmt.setInt(16, ag.getNumeroCilindros());
                stmt.setNull(17, Types.BOOLEAN);
                stmt.setNull(18, Types.DOUBLE);
            } else if (automovil instanceof AutomovilDiesel ad) {
                stmt.setNull(13, Types.DOUBLE);
                stmt.setNull(14, Types.DOUBLE);
                stmt.setDouble(15, ad.getCapacidadTanque());
                stmt.setInt(16, ad.getNumeroCilindros());
                stmt.setBoolean(17, ad.isTieneTurbo());
                stmt.setNull(18, Types.DOUBLE);
            } else if (automovil instanceof AutomovilHibrido ah) {
                stmt.setDouble(13, ah.getCapacidadBateria());
                stmt.setNull(14, Types.DOUBLE);
                stmt.setDouble(15, ah.getCapacidadTanque());
                stmt.setNull(16, Types.INTEGER);
                stmt.setNull(17, Types.BOOLEAN);
                stmt.setDouble(18, ah.getAutonomiaElectrica());
            }

            // ⬅️ AGREGAR EL PARÁMETRO 19 PARA LA URL DE IMAGEN
            stmt.setString(19, automovil.getImagenUrl());

            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
        }
    }

    // Obtener todos los automóviles
    public List<Automovil> obtenerTodosLosAutomoviles() throws SQLException, VehiculoException {
        List<Automovil> automoviles = new ArrayList<>();
        String sql = "SELECT * FROM vehiculos WHERE tipo_vehiculo = 'AUTOMOVIL' ORDER BY fecha_registro DESC";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Automovil automovil = construirAutomovilDesdeResultSet(rs);
                if (automovil != null) {
                    automoviles.add(automovil);
                }
            }
        }

        return automoviles;
    }

    // Buscar automóviles por tipo de energía
    public List<Automovil> buscarPorTipoEnergia(TipoEnergia tipoEnergia) throws SQLException, VehiculoException {
        List<Automovil> automoviles = new ArrayList<>();
        String sql = "SELECT * FROM vehiculos WHERE tipo_vehiculo = 'AUTOMOVIL' AND tipo_energia = ? " +
                "AND estado = 'DISPONIBLE' ORDER BY precio ASC";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, tipoEnergia.name());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Automovil automovil = construirAutomovilDesdeResultSet(rs);
                    if (automovil != null) {
                        automoviles.add(automovil);
                    }
                }
            }
        }

        return automoviles;
    }

    // Buscar por rango de precio
    public List<Automovil> buscarPorRangoPrecio(double precioMin, double precioMax)
            throws SQLException, VehiculoException {
        List<Automovil> automoviles = new ArrayList<>();
        String sql = "SELECT * FROM vehiculos WHERE tipo_vehiculo = 'AUTOMOVIL' " +
                "AND precio BETWEEN ? AND ? AND estado = 'DISPONIBLE' ORDER BY precio ASC";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setDouble(1, precioMin);
            stmt.setDouble(2, precioMax);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Automovil automovil = construirAutomovilDesdeResultSet(rs);
                    if (automovil != null) {
                        automoviles.add(automovil);
                    }
                }
            }
        }

        return automoviles;
    }

    // Buscar por marca y modelo
    public List<Automovil> buscarPorMarcaModelo(String marca, String modelo)
            throws SQLException, VehiculoException {
        List<Automovil> automoviles = new ArrayList<>();
        String sql = "SELECT * FROM vehiculos WHERE tipo_vehiculo = 'AUTOMOVIL' " +
                "AND (marca LIKE ? OR modelo LIKE ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            String busqueda = "%" + marca + "%";
            stmt.setString(1, busqueda);
            stmt.setString(2, busqueda);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Automovil automovil = construirAutomovilDesdeResultSet(rs);
                    if (automovil != null) {
                        automoviles.add(automovil);
                    }
                }
            }
        }

        return automoviles;
    }

    // Actualizar estado del vehículo
    public boolean actualizarEstado(String id, EstadoVehiculo nuevoEstado) throws SQLException {
        String sql = "UPDATE vehiculos SET estado = ? WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, nuevoEstado.name());
            stmt.setString(2, id);

            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
        }
    }

    // Eliminar vehículo
    public boolean eliminarVehiculo(String id) throws SQLException {
        String sql = "DELETE FROM vehiculos WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, id);

            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
        }
    }

    // En el método construirAutomovilDesdeResultSet, agregar esta línea:

    private Automovil construirAutomovilDesdeResultSet(ResultSet rs) throws SQLException, VehiculoException {
        String tipoEnergia = rs.getString("tipo_energia");
        String modelo = rs.getString("modelo");
        String color = rs.getString("color");
        int potencia = rs.getInt("potencia");
        double espacio = rs.getDouble("espacio");
        double precio = rs.getDouble("precio");
        String marca = rs.getString("marca");
        int año = rs.getInt("año");

        Automovil automovil = null;

        switch (tipoEnergia) {
            case "ELECTRICIDAD":
                double capacidadBateria = rs.getDouble("capacidad_bateria");
                double autonomia = rs.getDouble("autonomia");
                automovil = new AutomovilElectricidad(modelo, color, potencia, espacio,
                        precio, marca, año, capacidadBateria, autonomia);
                break;

            case "GASOLINA":
                double capacidadTanque = rs.getDouble("capacidad_tanque");
                int numeroCilindros = rs.getInt("numero_cilindros");
                automovil = new AutomovilGasolina(modelo, color, potencia, espacio,
                        precio, marca, año, capacidadTanque, numeroCilindros);
                break;

            case "DIESEL":
                capacidadTanque = rs.getDouble("capacidad_tanque");
                numeroCilindros = rs.getInt("numero_cilindros");
                boolean tieneTurbo = rs.getBoolean("tiene_turbo");
                automovil = new AutomovilDiesel(modelo, color, potencia, espacio,
                        precio, marca, año, capacidadTanque, numeroCilindros, tieneTurbo);
                break;

            case "HIBRIDO":
                capacidadBateria = rs.getDouble("capacidad_bateria");
                capacidadTanque = rs.getDouble("capacidad_tanque");
                double autonomiaElectrica = rs.getDouble("autonomia_electrica");
                automovil = new AutomovilHibrido(modelo, color, potencia, espacio,
                        precio, marca, año, capacidadBateria,
                        capacidadTanque, autonomiaElectrica);
                break;
        }

        if (automovil != null) {
            automovil.setId(rs.getString("id"));
            automovil.setKilometraje(rs.getInt("kilometraje"));
            automovil.setEstado(EstadoVehiculo.valueOf(rs.getString("estado")));
            automovil.setImagenUrl(rs.getString("imagen_url"));
        }

        return automovil;
    }

    // Obtener estadísticas
    public int contarVehiculosPorEstado(EstadoVehiculo estado) throws SQLException {
        String sql = "SELECT COUNT(*) as total FROM vehiculos WHERE estado = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, estado.name());

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total");
                }
            }
        }

        return 0;
    }

    // Agregar estos métodos a VehiculoDAO.java

    // Guardar scooter en la base de datos
    public boolean guardarScooter(Scooter scooter) throws SQLException {
        String sql = "INSERT INTO vehiculos (id, tipo_vehiculo, tipo_energia, marca, modelo, " +
                "año, color, potencia, precio, kilometraje, estado, " +
                "capacidad_bateria, autonomia, capacidad_tanque) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, scooter.getId());
            stmt.setString(2, "SCOOTER");
            stmt.setString(3, scooter.getTipoEnergia().name());
            stmt.setString(4, scooter.getMarca());
            stmt.setString(5, scooter.getModelo());
            stmt.setInt(6, scooter.getAño());
            stmt.setString(7, scooter.getColor());
            stmt.setInt(8, scooter.getPotencia());
            stmt.setDouble(9, scooter.getPrecio());
            stmt.setInt(10, scooter.getKilometraje());
            stmt.setString(11, scooter.getEstado().name());

            // Campos específicos según el tipo
            if (scooter instanceof ScooterElectricidad se) {
                stmt.setDouble(12, se.getCapacidadBateria());
                stmt.setDouble(13, se.getAutonomia());
                stmt.setNull(14, Types.DOUBLE);
            } else if (scooter instanceof ScooterGasolina sg) {
                stmt.setNull(12, Types.DOUBLE);
                stmt.setNull(13, Types.DOUBLE);
                stmt.setDouble(14, sg.getCapacidadTanque());
            }

            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
        }
    }

    // Obtener todos los scooters
    public List<Scooter> obtenerTodosLosScooters() throws SQLException, VehiculoException {
        List<Scooter> scooters = new ArrayList<>();
        String sql = "SELECT * FROM vehiculos WHERE tipo_vehiculo = 'SCOOTER' ORDER BY fecha_registro DESC";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Scooter scooter = construirScooterDesdeResultSet(rs);
                if (scooter != null) {
                    scooters.add(scooter);
                }
            }
        }

        return scooters;
    }

    // Buscar scooters por tipo de energía
    public List<Scooter> buscarScootersPorTipoEnergia(TipoEnergia tipoEnergia) throws SQLException, VehiculoException {
        List<Scooter> scooters = new ArrayList<>();
        String sql = "SELECT * FROM vehiculos WHERE tipo_vehiculo = 'SCOOTER' AND tipo_energia = ? " +
                "AND estado = 'DISPONIBLE' ORDER BY precio ASC";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, tipoEnergia.name());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Scooter scooter = construirScooterDesdeResultSet(rs);
                    if (scooter != null) {
                        scooters.add(scooter);
                    }
                }
            }
        }

        return scooters;
    }

    // Obtener TODOS los vehículos (Automóviles Y Scooters)
    public List<Object> obtenerTodosLosVehiculos() throws SQLException, VehiculoException {
        List<Object> vehiculos = new ArrayList<>();
        String sql = "SELECT * FROM vehiculos ORDER BY fecha_registro DESC";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String tipoVehiculo = rs.getString("tipo_vehiculo");

                if ("AUTOMOVIL".equals(tipoVehiculo)) {
                    Automovil automovil = construirAutomovilDesdeResultSet(rs);
                    if (automovil != null) {
                        vehiculos.add(automovil);
                    }
                } else if ("SCOOTER".equals(tipoVehiculo)) {
                    Scooter scooter = construirScooterDesdeResultSet(rs);
                    if (scooter != null) {
                        vehiculos.add(scooter);
                    }
                }
            }
        }

        return vehiculos;
    }

    // Método auxiliar para construir scooter desde ResultSet
    private Scooter construirScooterDesdeResultSet(ResultSet rs) throws SQLException, VehiculoException {
        String tipoEnergia = rs.getString("tipo_energia");
        String modelo = rs.getString("modelo");
        String color = rs.getString("color");
        int potencia = rs.getInt("potencia");
        double precio = rs.getDouble("precio");
        String marca = rs.getString("marca");
        int año = rs.getInt("año");

        Scooter scooter = null;

        switch (tipoEnergia) {
            case "ELECTRICIDAD":
                double capacidadBateria = rs.getDouble("capacidad_bateria");
                double autonomia = rs.getDouble("autonomia");
                scooter = new ScooterElectricidad(modelo, color, potencia,
                        precio, marca, año, capacidadBateria, autonomia);
                break;

            case "GASOLINA":
                double capacidadTanque = rs.getDouble("capacidad_tanque");
                scooter = new ScooterGasolina(modelo, color, potencia,
                        precio, marca, año, capacidadTanque);
                break;
        }

        if (scooter != null) {
            scooter.setId(rs.getString("id"));
            scooter.setKilometraje(rs.getInt("kilometraje"));
            scooter.setEstado(EstadoVehiculo.valueOf(rs.getString("estado")));
        }

        return scooter;
    }
}