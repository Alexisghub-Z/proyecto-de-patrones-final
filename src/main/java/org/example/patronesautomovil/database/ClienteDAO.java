package org.example.patronesautomovil.database;


import org.example.patronesautomovil.model.factorymethod.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {
    private Connection connection;

    public ClienteDAO() throws SQLException {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    /**
     * Guarda un cliente en la base de datos
     */
    public boolean guardarCliente(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO clientes (id, nombre, apellido, email, telefono, direccion, " +
                "tipo_cliente, limite_credito) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, cliente.getId());
            stmt.setString(2, cliente.getNombre());
            stmt.setString(3, cliente.getApellido());
            stmt.setString(4, cliente.getEmail());
            stmt.setString(5, cliente.getTelefono());
            stmt.setString(6, cliente.getDireccion());
            stmt.setString(7, cliente.getTipoCliente().name());
            stmt.setDouble(8, cliente.getLimiteCredito());

            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Obtiene todos los clientes
     */
    public List<Cliente> obtenerTodosLosClientes() throws SQLException {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT * FROM clientes ORDER BY fecha_registro DESC";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Cliente cliente = construirClienteDesdeResultSet(rs);
                if (cliente != null) {
                    clientes.add(cliente);
                }
            }
        }

        return clientes;
    }

    /**
     * Busca un cliente por ID
     */
    public Cliente obtenerClientePorId(String id) throws SQLException {
        String sql = "SELECT * FROM clientes WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return construirClienteDesdeResultSet(rs);
                }
            }
        }

        return null;
    }

    /**
     * Busca clientes por tipo
     */
    public List<Cliente> buscarPorTipo(TipoCliente tipo) throws SQLException {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT * FROM clientes WHERE tipo_cliente = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, tipo.name());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Cliente cliente = construirClienteDesdeResultSet(rs);
                    if (cliente != null) {
                        clientes.add(cliente);
                    }
                }
            }
        }

        return clientes;
    }

    /**
     * Busca clientes por nombre o email
     */
    public List<Cliente> buscarPorNombreOEmail(String texto) throws SQLException {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT * FROM clientes WHERE nombre LIKE ? OR apellido LIKE ? OR email LIKE ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            String busqueda = "%" + texto + "%";
            stmt.setString(1, busqueda);
            stmt.setString(2, busqueda);
            stmt.setString(3, busqueda);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Cliente cliente = construirClienteDesdeResultSet(rs);
                    if (cliente != null) {
                        clientes.add(cliente);
                    }
                }
            }
        }

        return clientes;
    }

    /**
     * Actualiza un cliente
     */
    public boolean actualizarCliente(Cliente cliente) throws SQLException {
        String sql = "UPDATE clientes SET nombre = ?, apellido = ?, email = ?, " +
                "telefono = ?, direccion = ?, limite_credito = ? WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, cliente.getNombre());
            stmt.setString(2, cliente.getApellido());
            stmt.setString(3, cliente.getEmail());
            stmt.setString(4, cliente.getTelefono());
            stmt.setString(5, cliente.getDireccion());
            stmt.setDouble(6, cliente.getLimiteCredito());
            stmt.setString(7, cliente.getId());

            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Elimina un cliente
     */
    public boolean eliminarCliente(String id) throws SQLException {
        String sql = "DELETE FROM clientes WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    /**
     * Construye un cliente desde un ResultSet aplicando Factory Method
     */
    private Cliente construirClienteDesdeResultSet(ResultSet rs) throws SQLException {
        String tipoCliente = rs.getString("tipo_cliente");
        String nombre = rs.getString("nombre");
        String apellido = rs.getString("apellido");
        String email = rs.getString("email");
        String telefono = rs.getString("telefono");
        String direccion = rs.getString("direccion");
        double limiteCredito = rs.getDouble("limite_credito");

        Cliente cliente = null;

        // Factory Method: crear el tipo correcto de cliente
        switch (tipoCliente) {
            case "CONTADO":
                cliente = new ClienteContado(nombre, apellido, email, telefono, direccion);
                break;

            case "CREDITO":
                cliente = new ClienteCredito(nombre, apellido, email, telefono, direccion, limiteCredito);
                break;

            case "EMPRESA":
                cliente = new ClienteEmpresa(nombre, apellido, email, telefono, direccion, limiteCredito);
                break;
        }

        if (cliente != null) {
            cliente.setId(rs.getString("id"));
        }

        return cliente;
    }

    /**
     * Cuenta clientes por tipo
     */
    public int contarClientesPorTipo(TipoCliente tipo) throws SQLException {
        String sql = "SELECT COUNT(*) as total FROM clientes WHERE tipo_cliente = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, tipo.name());

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total");
                }
            }
        }

        return 0;
    }
}
