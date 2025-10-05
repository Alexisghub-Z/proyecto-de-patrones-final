package org.example.patronesautomovil.model.factorymethod;

public class PedidoContado extends Pedido {

    public PedidoContado(double importe, String clienteId, String vehiculoId) {
        super(importe, clienteId, vehiculoId);
        this.tipoPago = TipoPago.CONTADO;
        this.cuotas = 1;
    }

    @Override
    public boolean valida() {
        // Pedidos al contado siempre son válidos (pago inmediato)
        this.estado = EstadoPedido.VALIDADO;
        return true;
    }

    @Override
    public double calcularImporteTotal() {
        // Sin intereses ni recargos
        return importe;
    }
}