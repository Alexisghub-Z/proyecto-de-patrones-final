package org.example.patronesautomovil.model.factorymethod;

public class ClienteCredito extends Cliente {

    public ClienteCredito(String nombre, String apellido, String email,
                          String telefono, String direccion, double limiteCredito) {
        super(nombre, apellido, email, telefono, direccion);
        this.tipoCliente = TipoCliente.CREDITO;
        this.limiteCredito = limiteCredito;
    }

    @Override
    protected Pedido creaPedido(double importe, String vehiculoId) {
        return new PedidoCredito(importe, this.id, vehiculoId, this.limiteCredito);
    }
}