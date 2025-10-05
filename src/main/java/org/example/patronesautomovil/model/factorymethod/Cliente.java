// src/main/java/org/example/patronesautomovil/model/factorymethod/Cliente.java
package org.example.patronesautomovil.model.factorymethod;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Clase abstracta Cliente - Implementa el patrón Factory Method
 * Define la interfaz común para todos los tipos de clientes
 */
public abstract class Cliente {
    protected String id;
    protected String nombre;
    protected String apellido;
    protected String email;
    protected String telefono;
    protected String direccion;
    protected TipoCliente tipoCliente;
    protected double limiteCredito;
    protected List<Pedido> pedidos;

    public Cliente(String nombre, String apellido, String email,
                   String telefono, String direccion) {
        this.id = UUID.randomUUID().toString();
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
        this.direccion = direccion;
        this.pedidos = new ArrayList<>();
    }

    /**
     * Factory Method - Cada subclase implementa su propia lógica de creación
     * @param importe Monto del pedido
     * @param vehiculoId ID del vehículo
     * @return Pedido creado según el tipo de cliente
     */
    protected abstract Pedido creaPedido(double importe, String vehiculoId);

    /**
     * Método template que usa el Factory Method
     */
    public Pedido nuevoPedido(double importe, String vehiculoId) {
        Pedido pedido = this.creaPedido(importe, vehiculoId);

        if (pedido.valida()) {
            pedidos.add(pedido);
            System.out.println("Pedido validado: " + pedido.getId() +
                    " - Cliente: " + getNombreCompleto());
            return pedido;
        } else {
            System.out.println("Pedido rechazado para: " + getNombreCompleto() +
                    " - Motivo: " + pedido.getMotivoRechazo());
            return null;
        }
    }

    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getNombreCompleto() { return nombre + " " + apellido; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public TipoCliente getTipoCliente() { return tipoCliente; }
    public void setTipoCliente(TipoCliente tipoCliente) { this.tipoCliente = tipoCliente; }

    public double getLimiteCredito() { return limiteCredito; }
    public void setLimiteCredito(double limiteCredito) { this.limiteCredito = limiteCredito; }

    public List<Pedido> getPedidos() { return pedidos; }
    public void setPedidos(List<Pedido> pedidos) { this.pedidos = pedidos; }

    @Override
    public String toString() {
        return String.format("%s (%s) - %s - Límite: $%.2f",
                getNombreCompleto(), tipoCliente, email, limiteCredito);
    }
}