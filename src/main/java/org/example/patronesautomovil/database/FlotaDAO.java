// src/main/java/org/example/patronesautomovil/database/FlotaDAO.java
package org.example.patronesautomovil.database;

import org.example.patronesautomovil.model.composite.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FlotaDAO {
    private Connection connection;

    public FlotaDAO() throws SQLException {
        try {
            this.connection = DatabaseConnection.getInstance().getConnection();
            System.out.println("✓ FlotaDAO: Conexión obtenida");

            // Prueba simple
            testConexion();

        } catch (SQLException e) {
            System.err.println("❌ ERROR EN FlotaDAO: " + e.getMessage());
            System.err.println("Código SQL: " + e.getErrorCode());
            System.err.println("SQLState: " + e.getSQLState());
            throw e;
        }
    }

    private void testConexion() throws SQLException {
        String sql = "SELECT COUNT(*) FROM componentes_flota";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                System.out.println("✓ Tabla componentes_flota accesible. Registros: " + rs.getInt(1));
            }
        }
    }

    /**
     * Guarda un componente de flota (vehículo o grupo)
     */
    public boolean guardarComponente(ComponenteFlota componente, String padreId) throws SQLException {
        String sql = "INSERT INTO componentes_flota (id, nombre, tipo_componente, padre_id, " +
                "vehiculo_id, cliente_id) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, componente.getId());
            stmt.setString(2, componente.getNombre());
            stmt.setString(3, componente.getTipoComponente());
            stmt.setString(4, padreId); // null si es raíz

            if (componente instanceof VehiculoFlota vf) {
                stmt.setString(5, vf.getVehiculoId());
            } else {
                stmt.setNull(5, Types.VARCHAR);
            }

            stmt.setString(6, componente.getClienteId());

            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Carga la jerarquía completa de flotas de un cliente
     * Implementación RECURSIVA
     */
    public List<ComponenteFlota> cargarFlotasCliente(String clienteId) throws SQLException {
        // Primero cargar todos los componentes del cliente
        Map<String, ComponenteFlota> mapaComponentes = new HashMap<>();
        Map<String, String> relacionesPadreHijo = new HashMap<>();

        String sql = "SELECT cf.*, v.marca, v.modelo, v.año, v.precio " +
                "FROM componentes_flota cf " +
                "LEFT JOIN vehiculos v ON cf.vehiculo_id = v.id " +
                "WHERE cf.cliente_id = ? " +
                "ORDER BY cf.padre_id IS NOT NULL, cf.padre_id, cf.orden, cf.fecha_creacion";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, clienteId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String id = rs.getString("id");
                    String nombre = rs.getString("nombre");
                    String tipoComponente = rs.getString("tipo_componente");
                    String padreId = rs.getString("padre_id");

                    ComponenteFlota componente;

                    if ("VEHICULO".equals(tipoComponente)) {
                        String vehiculoId = rs.getString("vehiculo_id");
                        String marca = rs.getString("marca");
                        String modelo = rs.getString("modelo");
                        int año = rs.getInt("año");
                        double precio = rs.getDouble("precio");

                        componente = new VehiculoFlota(id, nombre, clienteId,
                                vehiculoId, marca, modelo, año, precio);
                    } else {
                        componente = new GrupoFlota(id, nombre, clienteId);
                    }

                    mapaComponentes.put(id, componente);
                    if (padreId != null) {
                        relacionesPadreHijo.put(id, padreId);
                    }
                }
            }
        }

        // Construir jerarquía recursivamente
        List<ComponenteFlota> raices = new ArrayList<>();

        for (Map.Entry<String, ComponenteFlota> entry : mapaComponentes.entrySet()) {
            String componenteId = entry.getKey();
            ComponenteFlota componente = entry.getValue();

            if (relacionesPadreHijo.containsKey(componenteId)) {
                // Tiene padre, agregarlo al grupo padre
                String padreId = relacionesPadreHijo.get(componenteId);
                ComponenteFlota padre = mapaComponentes.get(padreId);

                if (padre instanceof GrupoFlota grupo) {
                    grupo.agregaComponente(componente);
                }
            } else {
                // No tiene padre, es raíz
                raices.add(componente);
            }
        }

        return raices;
    }

    /**
     * Obtiene un componente específico por ID con su jerarquía completa
     */
    public ComponenteFlota obtenerComponentePorId(String componenteId) throws SQLException {
        String sql = "SELECT cf.*, v.marca, v.modelo, v.año, v.precio " +
                "FROM componentes_flota cf " +
                "LEFT JOIN vehiculos v ON cf.vehiculo_id = v.id " +
                "WHERE cf.id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, componenteId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String id = rs.getString("id");
                    String nombre = rs.getString("nombre");
                    String tipoComponente = rs.getString("tipo_componente");
                    String clienteId = rs.getString("cliente_id");

                    if ("VEHICULO".equals(tipoComponente)) {
                        String vehiculoId = rs.getString("vehiculo_id");
                        String marca = rs.getString("marca");
                        String modelo = rs.getString("modelo");
                        int año = rs.getInt("año");
                        double precio = rs.getDouble("precio");

                        return new VehiculoFlota(id, nombre, clienteId,
                                vehiculoId, marca, modelo, año, precio);
                    } else {
                        GrupoFlota grupo = new GrupoFlota(id, nombre, clienteId);
                        cargarHijosGrupo(grupo);
                        return grupo;
                    }
                }
            }
        }

        return null;
    }

    /**
     * Carga recursivamente los hijos de un grupo
     */
    private void cargarHijosGrupo(GrupoFlota grupo) throws SQLException {
        String sql = "SELECT cf.*, v.marca, v.modelo, v.año, v.precio " +
                "FROM componentes_flota cf " +
                "LEFT JOIN vehiculos v ON cf.vehiculo_id = v.id " +
                "WHERE cf.padre_id = ? " +
                "ORDER BY cf.orden, cf.fecha_creacion";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, grupo.getId());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String id = rs.getString("id");
                    String nombre = rs.getString("nombre");
                    String tipoComponente = rs.getString("tipo_componente");
                    String clienteId = rs.getString("cliente_id");

                    ComponenteFlota hijo;

                    if ("VEHICULO".equals(tipoComponente)) {
                        String vehiculoId = rs.getString("vehiculo_id");
                        String marca = rs.getString("marca");
                        String modelo = rs.getString("modelo");
                        int año = rs.getInt("año");
                        double precio = rs.getDouble("precio");

                        hijo = new VehiculoFlota(id, nombre, clienteId,
                                vehiculoId, marca, modelo, año, precio);
                    } else {
                        hijo = new GrupoFlota(id, nombre, clienteId);
                        // Llamada RECURSIVA para cargar subgrupos
                        cargarHijosGrupo((GrupoFlota) hijo);
                    }

                    grupo.agregaComponente(hijo);
                }
            }
        }
    }

    /**
     * Elimina un componente y todos sus hijos (CASCADE)
     */
    public boolean eliminarComponente(String componenteId) throws SQLException {
        String sql = "DELETE FROM componentes_flota WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, componenteId);
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Actualiza el nombre de un componente
     */
    public boolean actualizarNombre(String componenteId, String nuevoNombre) throws SQLException {
        String sql = "UPDATE componentes_flota SET nombre = ? WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, nuevoNombre);
            stmt.setString(2, componenteId);
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Mueve un componente a otro padre
     */
    public boolean moverComponente(String componenteId, String nuevoPadreId) throws SQLException {
        String sql = "UPDATE componentes_flota SET padre_id = ? WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            if (nuevoPadreId == null) {
                stmt.setNull(1, Types.VARCHAR);
            } else {
                stmt.setString(1, nuevoPadreId);
            }
            stmt.setString(2, componenteId);
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Obtiene estadísticas de flotas de un cliente
     */
    public Map<String, Object> obtenerEstadisticasCliente(String clienteId) throws SQLException {
        Map<String, Object> stats = new HashMap<>();

        String sql = "SELECT " +
                "COUNT(CASE WHEN tipo_componente = 'GRUPO' THEN 1 END) as total_grupos, " +
                "COUNT(CASE WHEN tipo_componente = 'VEHICULO' THEN 1 END) as total_vehiculos, " +
                "SUM(CASE WHEN tipo_componente = 'VEHICULO' THEN v.precio ELSE 0 END) as valor_total " +
                "FROM componentes_flota cf " +
                "LEFT JOIN vehiculos v ON cf.vehiculo_id = v.id " +
                "WHERE cf.cliente_id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, clienteId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    stats.put("totalGrupos", rs.getInt("total_grupos"));
                    stats.put("totalVehiculos", rs.getInt("total_vehiculos"));
                    stats.put("valorTotal", rs.getDouble("valor_total"));
                }
            }
        }

        return stats;
    }
}
