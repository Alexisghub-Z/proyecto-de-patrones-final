package org.example.patronesautomovil.factory.builder;


import org.example.patronesautomovil.model.builder.*;
import org.example.patronesautomovil.model.prototype.*;

/**
 * ConstructorDocumentacion - Builder abstracto
 * Define los métodos para construir diferentes partes de la documentación
 */
public abstract class ConstructorDocumentacion {
    protected Documentacion documentacion;
    protected String clienteNombre;
    protected String vehiculoInfo;
    protected double importe;

    public void setDatosCliente(String clienteNombre, String vehiculoInfo, double importe) {
        this.clienteNombre = clienteNombre;
        this.vehiculoInfo = vehiculoInfo;
        this.importe = importe;
    }

    /**
     * Construye la solicitud de pedido
     */
    public abstract void construyeSolicitudPedido();

    /**
     * Construye la solicitud de matriculación
     */
    public abstract void construyeSolicitudMatriculacion();

    /**
     * Construye el certificado de cesión
     */
    public abstract void construyeCertificadoCesion();

    /**
     * Construye la factura
     */
    public abstract void construyeFactura();

    /**
     * Retorna el resultado de la construcción
     */
    public Documentacion resultado() {
        return documentacion;
    }
}