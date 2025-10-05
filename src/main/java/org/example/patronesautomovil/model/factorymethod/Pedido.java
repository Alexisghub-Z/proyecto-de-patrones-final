package org.example.patronesautomovil.model.factorymethod;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Clase abstracta Pedido - Producto del Factory Method
 */
public abstract class Pedido {
    protected String id;
    protected double importe;
    protected String clienteId;
    protected String vehiculoId;
    protected TipoPago tipoPago;
    protected EstadoPedido estado;
    protected int cuotas;
    protected double interesAplicado;
    protected LocalDateTime fechaPedido;
    protected LocalDateTime fechaValidacion;
    protected String motivoRechazo;

    public Pedido(double importe, String clienteId, String vehiculoId) {
        this.id = UUID.randomUUID().toString();
        this.importe = importe;
        this.clienteId = clienteId;
        this.vehiculoId = vehiculoId;
        this.estado = EstadoPedido.PENDIENTE;
        this.fechaPedido = LocalDateTime.now();
        this.cuotas = 1;
        this.interesAplicado = 0.0;
    }

    /**
     * Valida si el pedido cumple con las reglas de negocio
     */
    public abstract boolean valida();

    /**
     * Calcula el importe total con intereses si aplica
     */
    public abstract double calcularImporteTotal();

    /**
     * Procesa el pago del pedido
     */
    public void paga() {
        if (valida()) {
            this.estado = EstadoPedido.PAGADO;
            this.fechaValidacion = LocalDateTime.now();
            System.out.println(String.format(
                    "✓ Pedido %s pagado: $%.2f (%s)",
                    id.substring(0, 8), calcularImporteTotal(), tipoPago
            ));
        } else {
            System.out.println("✗ No se puede procesar el pago: " + motivoRechazo);
        }
    }

    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public double getImporte() { return importe; }
    public void setImporte(double importe) { this.importe = importe; }

    public String getClienteId() { return clienteId; }
    public void setClienteId(String clienteId) { this.clienteId = clienteId; }

    public String getVehiculoId() { return vehiculoId; }
    public void setVehiculoId(String vehiculoId) { this.vehiculoId = vehiculoId; }

    public TipoPago getTipoPago() { return tipoPago; }
    public void setTipoPago(TipoPago tipoPago) { this.tipoPago = tipoPago; }

    public EstadoPedido getEstado() { return estado; }
    public void setEstado(EstadoPedido estado) { this.estado = estado; }

    public int getCuotas() { return cuotas; }
    public void setCuotas(int cuotas) { this.cuotas = cuotas; }

    public double getInteresAplicado() { return interesAplicado; }
    public void setInteresAplicado(double interesAplicado) { this.interesAplicado = interesAplicado; }

    public LocalDateTime getFechaPedido() { return fechaPedido; }
    public void setFechaPedido(LocalDateTime fechaPedido) { this.fechaPedido = fechaPedido; }

    public LocalDateTime getFechaValidacion() { return fechaValidacion; }
    public void setFechaValidacion(LocalDateTime fechaValidacion) { this.fechaValidacion = fechaValidacion; }

    public String getMotivoRechazo() { return motivoRechazo; }
    public void setMotivoRechazo(String motivoRechazo) { this.motivoRechazo = motivoRechazo; }
}