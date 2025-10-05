package org.example.patronesautomovil.model.factorymethod;
// src/main/java/org/example/patronesautomovil/model/ClienteContado.java

/**
 * Cliente que paga al contado - Factory Method crea PedidoContado
 */
public class ClienteContado extends Cliente {

    public ClienteContado(String nombre, String apellido, String email,
                          String telefono, String direccion) {
        super(nombre, apellido, email, telefono, direccion);
        this.tipoCliente = TipoCliente.CONTADO;
        this.limiteCredito = 0;
    }

    @Override
    protected Pedido creaPedido(double importe, String vehiculoId) {
        return new PedidoContado(importe, this.id, vehiculoId);
    }
}
