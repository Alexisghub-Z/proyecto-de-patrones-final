package org.example.patronesautomovil.model.factorymethod;

public class PedidoEmpresa extends Pedido {
    private double limiteCredito;
    private static final double INTERES_MENSUAL = 0.008; // 0.8% mensual (menor que particulares)

    public PedidoEmpresa(double importe, String clienteId, String vehiculoId, double limiteCredito) {
        super(importe, clienteId, vehiculoId);
        this.tipoPago = TipoPago.CREDITO;
        this.limiteCredito = limiteCredito;
        this.cuotas = 24; // 2 años por defecto para empresas
        this.interesAplicado = INTERES_MENSUAL * 100;
    }

    @Override
    public boolean valida() {
        // Empresas tienen reglas más flexibles
        if (importe > limiteCredito) {
            motivoRechazo = String.format("Excede límite corporativo: $%.2f", limiteCredito);
            return false;
        }

        this.estado = EstadoPedido.VALIDADO;
        return true;
    }

    @Override
    public double calcularImporteTotal() {
        // Interés preferencial para empresas
        double tasaMensual = INTERES_MENSUAL;
        return importe * Math.pow(1 + tasaMensual, cuotas);
    }

    public double getLimiteCredito() { return limiteCredito; }
}
