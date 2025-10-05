package org.example.patronesautomovil.database;


import org.example.patronesautomovil.model.factorymethod.*;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {
    private Connection connection;

    public PedidoDAO() throws SQLException {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    /**
     * Guarda un pedido en la base de datos
     */
    public boolean guardarPedido(Pedido pedido) throws SQLException {
        String sql = "INSERT INTO pedidos (id, cliente_id, vehiculo_id, importe, tipo_pago, " +
                "estado, cuotas, interes_aplicado, fecha_pedido, fecha_validacion) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, pedido.getId());
            stmt.setString(2, pedido.getClienteId());
            stmt.setString(3, pedido.getVehiculoId());
            stmt.setDouble(4, pedido.getImporte());
            stmt.setString(5, pedido.getTipoPago().name());
            stmt.setString(6, pedido.getEstado().name());
            stmt.setInt(7, pedido.getCuotas());
            stmt.setDouble(8, pedido.getInteresAplicado());
            stmt.setTimestamp(9, Timestamp.valueOf(pedido.getFechaPedido()));

            if (pedido.getFechaValidacion() != null) {
                stmt.setTimestamp(10, Timestamp.valueOf(pedido.getFechaValidacion()));
            } else {
                stmt.setNull(10, Types.TIMESTAMP);
            }

            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Obtiene todos los pedidos
     */
    public List<Pedido> obtenerTodosLosPedidos() throws SQLException {
        List<Pedido> pedidos = new ArrayList<>();
        String sql = "SELECT * FROM pedidos ORDER BY fecha_pedido DESC";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Pedido pedido = construirPedidoDesdeResultSet(rs);
                if (pedido != null) {
                    pedidos.add(pedido);
                }
            }
        }

        return pedidos;
    }

    /**
     * Obtiene pedidos de un cliente específico
     */
    public List<Pedido> obtenerPedidosPorCliente(String clienteId) throws SQLException {
        List<Pedido> pedidos = new ArrayList<>();
        String sql = "SELECT * FROM pedidos WHERE cliente_id = ? ORDER BY fecha_pedido DESC";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, clienteId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Pedido pedido = construirPedidoDesdeResultSet(rs);
                    if (pedido != null) {
                        pedidos.add(pedido);
                    }
                }
            }
        }

        return pedidos;
    }

    /**
     * Obtiene un pedido por ID
     */
    public Pedido obtenerPedidoPorId(String id) throws SQLException {
        String sql = "SELECT * FROM pedidos WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return construirPedidoDesdeResultSet(rs);
                }
            }
        }

        return null;
    }

    /**
     * Busca pedidos por estado
     */
    public List<Pedido> buscarPorEstado(EstadoPedido estado) throws SQLException {
        List<Pedido> pedidos = new ArrayList<>();
        String sql = "SELECT * FROM pedidos WHERE estado = ? ORDER BY fecha_pedido DESC";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, estado.name());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Pedido pedido = construirPedidoDesdeResultSet(rs);
                    if (pedido != null) {
                        pedidos.add(pedido);
                    }
                }
            }
        }

        return pedidos;
    }

    /**
     * Actualiza el estado de un pedido
     */
    public boolean actualizarEstado(String id, EstadoPedido nuevoEstado) throws SQLException {
        String sql = "UPDATE pedidos SET estado = ?, fecha_validacion = ? WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, nuevoEstado.name());

            if (nuevoEstado == EstadoPedido.VALIDADO || nuevoEstado == EstadoPedido.PAGADO) {
                stmt.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now()));
            } else {
                stmt.setNull(2, Types.TIMESTAMP);
            }

            stmt.setString(3, id);

            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Elimina un pedido
     */
    public boolean eliminarPedido(String id) throws SQLException {
        String sql = "DELETE FROM pedidos WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Construye un pedido desde ResultSet
     */
    private Pedido construirPedidoDesdeResultSet(ResultSet rs) throws SQLException {
        String tipoPago = rs.getString("tipo_pago");
        double importe = rs.getDouble("importe");
        String clienteId = rs.getString("cliente_id");
        String vehiculoId = rs.getString("vehiculo_id");

        Pedido pedido;

        if ("CONTADO".equals(tipoPago)) {
            pedido = new PedidoContado(importe, clienteId, vehiculoId);
        } else {
            double limite = obtenerLimiteCreditoCliente(clienteId);
            pedido = new PedidoCredito(importe, clienteId, vehiculoId, limite);
        }

        pedido.setId(rs.getString("id"));
        pedido.setEstado(EstadoPedido.valueOf(rs.getString("estado")));
        pedido.setCuotas(rs.getInt("cuotas"));

        Timestamp fechaValidacion = rs.getTimestamp("fecha_validacion");
        if (fechaValidacion != null) {
            pedido.setFechaValidacion(fechaValidacion.toLocalDateTime());
        }

        return pedido;
    }

    /**
     * Obtiene el límite de crédito de un cliente
     */
    private double obtenerLimiteCreditoCliente(String clienteId) throws SQLException {
        String sql = "SELECT limite_credito FROM clientes WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, clienteId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("limite_credito");
                }
            }
        }

        return 0.0;
    }

    /**
     * Cuenta pedidos por estado
     */
    public int contarPedidosPorEstado(EstadoPedido estado) throws SQLException {
        String sql = "SELECT COUNT(*) as total FROM pedidos WHERE estado = ?";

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

    /**
     * Calcula el total de ventas
     */
    public double calcularTotalVentas() throws SQLException {
        String sql = "SELECT SUM(importe) as total FROM pedidos WHERE estado = 'PAGADO'";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getDouble("total");
            }
        }

        return 0.0;
    }
}