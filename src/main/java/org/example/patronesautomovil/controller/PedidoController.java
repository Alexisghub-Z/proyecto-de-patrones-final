package org.example.patronesautomovil.controller;


import org.example.patronesautomovil.database.PedidoDAO;
import org.example.patronesautomovil.model.factorymethod.*;
import java.sql.SQLException;
import java.util.List;

public class PedidoController {
    private PedidoDAO pedidoDAO;

    public PedidoController() throws SQLException {
        this.pedidoDAO = new PedidoDAO();
    }

    /**
     * Crea un pedido usando Factory Method del cliente
     */
    public Pedido crearPedido(Cliente cliente, String vehiculoId, double importe) {
        return cliente.nuevoPedido(importe, vehiculoId);
    }

    public boolean guardarPedido(Pedido pedido) throws SQLException {
        if (pedido == null) {
            return false;
        }
        return pedidoDAO.guardarPedido(pedido);
    }

    public List<Pedido> obtenerTodosLosPedidos() throws SQLException {
        return pedidoDAO.obtenerTodosLosPedidos();
    }

    public List<Pedido> obtenerPedidosPorCliente(String clienteId) throws SQLException {
        return pedidoDAO.obtenerPedidosPorCliente(clienteId);
    }

    public Pedido obtenerPedidoPorId(String id) throws SQLException {
        return pedidoDAO.obtenerPedidoPorId(id);
    }

    public List<Pedido> buscarPorEstado(EstadoPedido estado) throws SQLException {
        return pedidoDAO.buscarPorEstado(estado);
    }

    public boolean actualizarEstado(String id, EstadoPedido nuevoEstado) throws SQLException {
        return pedidoDAO.actualizarEstado(id, nuevoEstado);
    }

    public boolean eliminarPedido(String id) throws SQLException {
        return pedidoDAO.eliminarPedido(id);
    }

    public double calcularTotalVentas() throws SQLException {
        return pedidoDAO.calcularTotalVentas();
    }
}
