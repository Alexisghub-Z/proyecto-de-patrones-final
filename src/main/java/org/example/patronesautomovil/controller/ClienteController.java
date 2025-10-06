package org.example.patronesautomovil.controller;

import org.example.patronesautomovil.database.ClienteDAO;
import org.example.patronesautomovil.model.factorymethod.*;
import java.sql.SQLException;
import java.util.List;

public class ClienteController {
    private ClienteDAO clienteDAO;

    public ClienteController() throws SQLException {
        this.clienteDAO = new ClienteDAO();
    }

    /**
     * Crea un cliente según el tipo (Factory Method)
     */
    public Cliente crearCliente(TipoCliente tipo, String nombre, String apellido,
                                String email, String telefono, String direccion,
                                double limiteCredito) {
        return switch (tipo) {
            case CONTADO -> new ClienteContado(nombre, apellido, email, telefono, direccion);
            case CREDITO -> new ClienteCredito(nombre, apellido, email, telefono, direccion, limiteCredito);
            case EMPRESA -> new ClienteEmpresa(nombre, apellido, email, telefono, direccion, limiteCredito);
        };
    }

    public boolean guardarCliente(Cliente cliente) throws SQLException {
        return clienteDAO.guardarCliente(cliente);
    }

    public List<Cliente> obtenerTodosLosClientes() throws SQLException {
        return clienteDAO.obtenerTodosLosClientes();
    }

    public Cliente obtenerClientePorId(String id) throws SQLException {
        return clienteDAO.obtenerClientePorId(id);
    }

    public List<Cliente> buscarPorTipo(TipoCliente tipo) throws SQLException {
        return clienteDAO.buscarPorTipo(tipo);
    }

    public List<Cliente> buscarPorNombreOEmail(String texto) throws SQLException {
        return clienteDAO.buscarPorNombreOEmail(texto);
    }

    public boolean actualizarCliente(Cliente cliente) throws SQLException {
        return clienteDAO.actualizarCliente(cliente);
    }

    public boolean eliminarCliente(String id) throws SQLException {
        return clienteDAO.eliminarCliente(id);
    }


}