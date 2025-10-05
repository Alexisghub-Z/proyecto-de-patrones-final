// src/main/java/org/example/patronesautomovil/factory/builder/ConstructorDocumentacionPdfAdapter.java
package org.example.patronesautomovil.factory.builder;

import org.example.patronesautomovil.model.builder.DocumentacionPdf;
import org.example.patronesautomovil.model.adapter.DocumentoPdfAdapter;
import org.example.patronesautomovil.model.prototype.*;

/**
 * ConstructorDocumentacionPdfAdapter - Builder que usa el ADAPTER
 *
 * Construye documentación en formato PDF usando DocumentoPdfAdapter
 * que internamente usa ComponentePdf (librería externa)
 *
 * Demuestra cómo el patrón ADAPTER se integra con BUILDER sin modificar código existente
 */
public class ConstructorDocumentacionPdfAdapter extends ConstructorDocumentacion {

    public ConstructorDocumentacionPdfAdapter() {
        this.documentacion = new DocumentacionPdf();
        System.out.println("[Builder + Adapter] Usando DocumentoPdfAdapter para generar PDFs reales");
    }

    @Override
    public void construyeSolicitudPedido() {
        // Usa el ADAPTER en lugar de OrdenPedido normal
        DocumentoPdfAdapter doc = new DocumentoPdfAdapter(TipoDocumento.ORDEN_PEDIDO);
        String contenido = doc.generarContenido(clienteNombre, vehiculoInfo, importe);
        doc.rellena(contenido);

        documentacion.getDocumentos().add(doc);
        System.out.println("✓ Solicitud de pedido PDF (Adapter) construida");
    }

    @Override
    public void construyeSolicitudMatriculacion() {
        DocumentoPdfAdapter doc = new DocumentoPdfAdapter(TipoDocumento.SOLICITUD_MATRICULACION);
        String contenido = doc.generarContenido(clienteNombre, vehiculoInfo, importe);
        doc.rellena(contenido);

        documentacion.getDocumentos().add(doc);
        System.out.println("✓ Solicitud de matriculación PDF (Adapter) construida");
    }

    @Override
    public void construyeCertificadoCesion() {
        DocumentoPdfAdapter doc = new DocumentoPdfAdapter(TipoDocumento.CERTIFICADO_CESION);
        String contenido = doc.generarContenido(clienteNombre, vehiculoInfo, importe);
        doc.rellena(contenido);

        documentacion.getDocumentos().add(doc);
        System.out.println("✓ Certificado de cesión PDF (Adapter) construido");
    }

    @Override
    public void construyeFactura() {
        DocumentoPdfAdapter doc = new DocumentoPdfAdapter(TipoDocumento.FACTURA);
        String contenido = doc.generarContenido(clienteNombre, vehiculoInfo, importe);
        doc.rellena(contenido);

        documentacion.getDocumentos().add(doc);
        System.out.println("✓ Factura PDF (Adapter) construida");
    }
}