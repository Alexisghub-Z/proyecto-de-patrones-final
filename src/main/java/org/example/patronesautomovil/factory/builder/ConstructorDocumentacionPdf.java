package org.example.patronesautomovil.factory.builder;


import org.example.patronesautomovil.model.builder.DocumentacionPdf;
import org.example.patronesautomovil.model.prototype.*;

/**
 * ConstructorDocumentacionPdf - ConcreteBuilder
 * Construye documentación en formato PDF (simulado)
 */
public class ConstructorDocumentacionPdf extends ConstructorDocumentacion {

    public ConstructorDocumentacionPdf() {
        this.documentacion = new DocumentacionPdf();
    }

    @Override
    public void construyeSolicitudPedido() {
        OrdenPedido doc = new OrdenPedido();
        String pdfDoc = String.format(
                "<pdf:orden-pedido>\n" +
                        "  <campo nombre='Cliente'>%s</campo>\n" +
                        "  <campo nombre='Vehículo'>%s</campo>\n" +
                        "  <campo nombre='Importe'>%.2f</campo>\n" +
                        "</pdf:orden-pedido>",
                clienteNombre, vehiculoInfo, importe
        );

        doc.rellena(pdfDoc);
        documentacion.getDocumentos().add(doc);
        System.out.println("✓ Solicitud de pedido PDF construida");
    }

    @Override
    public void construyeSolicitudMatriculacion() {
        SolicitudMatriculacion doc = new SolicitudMatriculacion();
        String pdfDoc = String.format(
                "<pdf:solicitud-matriculacion>\n" +
                        "  <campo nombre='Solicitante'>%s</campo>\n" +
                        "  <campo nombre='Vehículo'>%s</campo>\n" +
                        "</pdf:solicitud-matriculacion>",
                clienteNombre, vehiculoInfo
        );

        doc.rellena(pdfDoc);
        documentacion.getDocumentos().add(doc);
        System.out.println("✓ Solicitud de matriculación PDF construida");
    }

    @Override
    public void construyeCertificadoCesion() {
        CertificadoCesion doc = new CertificadoCesion();
        String pdfDoc = String.format(
                "<pdf:certificado-cesion>\n" +
                        "  <campo nombre='Nuevo Propietario'>%s</campo>\n" +
                        "  <campo nombre='Vehículo'>%s</campo>\n" +
                        "  <campo nombre='Importe'>%.2f</campo>\n" +
                        "</pdf:certificado-cesion>",
                clienteNombre, vehiculoInfo, importe
        );

        doc.rellena(pdfDoc);
        documentacion.getDocumentos().add(doc);
        System.out.println("✓ Certificado de cesión PDF construido");
    }

    @Override
    public void construyeFactura() {
        Factura doc = new Factura();
        double iva = importe * 0.16;
        double total = importe + iva;

        String pdfDoc = String.format(
                "<pdf:factura>\n" +
                        "  <campo nombre='Cliente'>%s</campo>\n" +
                        "  <campo nombre='Concepto'>%s</campo>\n" +
                        "  <campo nombre='Subtotal'>%.2f</campo>\n" +
                        "  <campo nombre='IVA'>%.2f</campo>\n" +
                        "  <campo nombre='Total'>%.2f</campo>\n" +
                        "</pdf:factura>",
                clienteNombre, vehiculoInfo, importe, iva, total
        );

        doc.rellena(pdfDoc);
        documentacion.getDocumentos().add(doc);
        System.out.println("✓ Factura PDF construida");
    }
}