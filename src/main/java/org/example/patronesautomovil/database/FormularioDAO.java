// src/main/java/org/example/patronesautomovil/database/FormularioDAO.java
package org.example.patronesautomovil.database;

import org.example.patronesautomovil.model.bridge.*;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * FormularioDAO - Acceso a datos para formularios de matriculación
 */
public class FormularioDAO {
    private Connection connection;

    public FormularioDAO() throws SQLException {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    /**
     * Guarda un formulario en la base de datos
     */
    public boolean guardarFormulario(FormularioMatriculacion formulario) throws SQLException {
        String sql = "INSERT INTO formularios_matriculacion " +
                "(id, cliente_id, vehiculo_id, pais, tipo_tramite, uso_vehiculo, " +
                "matricula_anterior, identificacion_propietario, tipo_implementacion, " +
                "contenido_generado, fecha_solicitud) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, formulario.getId());
            stmt.setString(2, formulario.getClienteId());
            stmt.setString(3, formulario.getVehiculoId());
            stmt.setString(4, formulario.obtenerPais());
            stmt.setString(5, formulario.getTipoTramite().name());
            stmt.setString(6, formulario.getUsoVehiculo().name());
            stmt.setString(7, formulario.getMatriculaAnterior());
            stmt.setString(8, formulario.getIdentificacionPropietario());

            // Detectar tipo de implementación
            String tipoImpl = formulario.getImplementacion() instanceof FormHtmlImpl ?
                    "HTML" : "JAVAFX";
            stmt.setString(9, tipoImpl);

            stmt.setString(10, formulario.generaDocumento());
            stmt.setDate(11, Date.valueOf(formulario.getFechaSolicitud()));

            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Obtiene todos los formularios
     */
    public List<FormularioInfo> obtenerTodosLosFormularios() throws SQLException {
        List<FormularioInfo> formularios = new ArrayList<>();
        String sql = "SELECT f.*, c.nombre, c.apellido, v.marca, v.modelo, v.año " +
                "FROM formularios_matriculacion f " +
                "LEFT JOIN clientes c ON f.cliente_id = c.id " +
                "LEFT JOIN vehiculos v ON f.vehiculo_id = v.id " +
                "ORDER BY f.fecha_generacion DESC";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                FormularioInfo info = new FormularioInfo();
                info.id = rs.getString("id");
                info.clienteId = rs.getString("cliente_id");
                info.vehiculoId = rs.getString("vehiculo_id");
                info.pais = rs.getString("pais");
                info.tipoTramite = TipoTramite.valueOf(rs.getString("tipo_tramite"));
                info.usoVehiculo = UsoVehiculo.valueOf(rs.getString("uso_vehiculo"));
                info.matriculaAnterior = rs.getString("matricula_anterior");
                info.identificacion = rs.getString("identificacion_propietario");
                info.tipoImplementacion = rs.getString("tipo_implementacion");
                info.fechaSolicitud = rs.getDate("fecha_solicitud").toLocalDate();
                info.fechaGeneracion = rs.getTimestamp("fecha_generacion").toLocalDateTime();

                // Datos unidos
                info.clienteNombre = rs.getString("nombre") + " " + rs.getString("apellido");
                info.vehiculoInfo = rs.getString("marca") + " " +
                        rs.getString("modelo") + " " + rs.getInt("año");

                formularios.add(info);
            }
        }

        return formularios;
    }

    /**
     * Busca formularios por cliente
     */
    public List<FormularioInfo> buscarPorCliente(String clienteId) throws SQLException {
        List<FormularioInfo> formularios = new ArrayList<>();
        String sql = "SELECT f.*, c.nombre, c.apellido, v.marca, v.modelo, v.año " +
                "FROM formularios_matriculacion f " +
                "LEFT JOIN clientes c ON f.cliente_id = c.id " +
                "LEFT JOIN vehiculos v ON f.vehiculo_id = v.id " +
                "WHERE f.cliente_id = ? " +
                "ORDER BY f.fecha_generacion DESC";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, clienteId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    FormularioInfo info = construirFormularioInfo(rs);
                    formularios.add(info);
                }
            }
        }

        return formularios;
    }

    /**
     * Busca formularios por país
     */
    public List<FormularioInfo> buscarPorPais(String pais) throws SQLException {
        List<FormularioInfo> formularios = new ArrayList<>();
        String sql = "SELECT f.*, c.nombre, c.apellido, v.marca, v.modelo, v.año " +
                "FROM formularios_matriculacion f " +
                "LEFT JOIN clientes c ON f.cliente_id = c.id " +
                "LEFT JOIN vehiculos v ON f.vehiculo_id = v.id " +
                "WHERE f.pais = ? " +
                "ORDER BY f.fecha_generacion DESC";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, pais);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    FormularioInfo info = construirFormularioInfo(rs);
                    formularios.add(info);
                }
            }
        }

        return formularios;
    }

    /**
     * Obtiene un formulario por ID con su contenido completo
     */
    public FormularioCompleto obtenerFormularioPorId(String id) throws SQLException {
        String sql = "SELECT f.*, c.nombre, c.apellido, v.marca, v.modelo, v.año " +
                "FROM formularios_matriculacion f " +
                "LEFT JOIN clientes c ON f.cliente_id = c.id " +
                "LEFT JOIN vehiculos v ON f.vehiculo_id = v.id " +
                "WHERE f.id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    FormularioCompleto completo = new FormularioCompleto();
                    completo.info = construirFormularioInfo(rs);
                    completo.contenidoGenerado = rs.getString("contenido_generado");
                    return completo;
                }
            }
        }

        return null;
    }

    /**
     * Elimina un formulario
     */
    public boolean eliminarFormulario(String id) throws SQLException {
        String sql = "DELETE FROM formularios_matriculacion WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Cuenta formularios por país
     */
    public int contarFormulariosPorPais(String pais) throws SQLException {
        String sql = "SELECT COUNT(*) as total FROM formularios_matriculacion WHERE pais = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, pais);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total");
                }
            }
        }

        return 0;
    }

    /**
     * Método auxiliar para construir FormularioInfo desde ResultSet
     */
    private FormularioInfo construirFormularioInfo(ResultSet rs) throws SQLException {
        FormularioInfo info = new FormularioInfo();
        info.id = rs.getString("id");
        info.clienteId = rs.getString("cliente_id");
        info.vehiculoId = rs.getString("vehiculo_id");
        info.pais = rs.getString("pais");
        info.tipoTramite = TipoTramite.valueOf(rs.getString("tipo_tramite"));
        info.usoVehiculo = UsoVehiculo.valueOf(rs.getString("uso_vehiculo"));
        info.matriculaAnterior = rs.getString("matricula_anterior");
        info.identificacion = rs.getString("identificacion_propietario");
        info.tipoImplementacion = rs.getString("tipo_implementacion");
        info.fechaSolicitud = rs.getDate("fecha_solicitud").toLocalDate();
        info.fechaGeneracion = rs.getTimestamp("fecha_generacion").toLocalDateTime();

        // Datos unidos
        String nombre = rs.getString("nombre");
        String apellido = rs.getString("apellido");
        info.clienteNombre = (nombre != null && apellido != null) ?
                nombre + " " + apellido : "N/A";

        String marca = rs.getString("marca");
        String modelo = rs.getString("modelo");
        int año = rs.getInt("año");
        info.vehiculoInfo = (marca != null && modelo != null) ?
                marca + " " + modelo + " " + año : "N/A";

        return info;
    }

    /**
     * Clase interna para información resumida de formularios
     */
    public static class FormularioInfo {
        public String id;
        public String clienteId;
        public String vehiculoId;
        public String pais;
        public TipoTramite tipoTramite;
        public UsoVehiculo usoVehiculo;
        public String matriculaAnterior;
        public String identificacion;
        public String tipoImplementacion;
        public LocalDate fechaSolicitud;
        public java.time.LocalDateTime fechaGeneracion;

        // Datos unidos
        public String clienteNombre;
        public String vehiculoInfo;
    }

    /**
     * Clase interna para formulario completo con contenido
     */
    public static class FormularioCompleto {
        public FormularioInfo info;
        public String contenidoGenerado;
    }
}