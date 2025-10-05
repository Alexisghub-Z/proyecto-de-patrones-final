package org.example.patronesautomovil.model.factorymethod;

public class PedidoCredito extends Pedido {
    private double limiteCredito;
    private static final double MONTO_MINIMO = 10000.0;
    private static final double MONTO_MAXIMO = 80000.0;
    private static final double INTERES_MENSUAL = 0.015; // 1.5% mensual

    public PedidoCredito(double importe, String clienteId, String vehiculoId, double limiteCredito) {
        super(importe, clienteId, vehiculoId);
        this.tipoPago = TipoPago.CREDITO;
        this.limiteCredito = limiteCredito;
        this.cuotas = calcularCuotasOptimas();
        this.interesAplicado = INTERES_MENSUAL * 100; // Guardamos como porcentaje
    }

    @Override
    public boolean valida() {
        // Validación 1: Rango de monto
        if (importe < MONTO_MINIMO) {
            motivoRechazo = String.format("Monto mínimo para crédito: $%.2f", MONTO_MINIMO);
            return false;
        }

        if (importe > MONTO_MAXIMO) {
            motivoRechazo = String.format("Monto máximo para crédito: $%.2f", MONTO_MAXIMO);
            return false;
        }

        // Validación 2: Límite de crédito del cliente
        if (importe > limiteCredito) {
            motivoRechazo = String.format("Excede límite de crédito: $%.2f", limiteCredito);
            return false;
        }

        this.estado = EstadoPedido.VALIDADO;
        return true;
    }

    @Override
    public double calcularImporteTotal() {
        // Calcula con interés compuesto
        double tasaMensual = INTERES_MENSUAL;
        return importe * Math.pow(1 + tasaMensual, cuotas);
    }

    private int calcularCuotasOptimas() {
        // Lógica simple: más monto = más cuotas (máximo 36)
        if (importe < 20000) return 12;
        if (importe < 40000) return 24;
        return 36;
    }

    public double getLimiteCredito() { return limiteCredito; }
}