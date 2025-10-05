package org.example.patronesautomovil.factory.builder;


import org.example.patronesautomovil.model.builder.DocumentacionHtml;
import org.example.patronesautomovil.model.prototype.*;

/**
 * ConstructorDocumentacionHtml - ConcreteBuilder
 * Construye documentación en formato HTML
 */
public class ConstructorDocumentacionHtml extends ConstructorDocumentacion {

    public ConstructorDocumentacionHtml() {
        this.documentacion = new DocumentacionHtml();
    }

    @Override
    public void construyeSolicitudPedido() {
        OrdenPedido doc = new OrdenPedido();
        String contenido = doc.generarContenido(clienteNombre, vehiculoInfo, importe);

        // Convertir a formato HTML
        String htmlDoc = String.format(
                "<div class='orden-pedido'>\n" +
                        "  <h2>Solicitud de Pedido</h2>\n" +
                        "  <p><strong>Cliente:</strong> %s</p>\n" +
                        "  <p><strong>Vehículo:</strong> %s</p>\n" +
                        "  <p><strong>Importe:</strong> $%.2f</p>\n" +
                        "</div>",
                clienteNombre, vehiculoInfo, importe
        );

        doc.rellena(htmlDoc);
        documentacion.getDocumentos().add(doc);
        System.out.println("✓ Solicitud de pedido HTML construida");
    }

    @Override
    public void construyeSolicitudMatriculacion() {
        SolicitudMatriculacion doc = new SolicitudMatriculacion();
        String htmlDoc = String.format(
                "<div class='solicitud-matriculacion'>\n" +
                        "  <h2>Solicitud de Matriculación</h2>\n" +
                        "  <p><strong>Solicitante:</strong> %s</p>\n" +
                        "  <p><strong>Vehículo:</strong> %s</p>\n" +
                        "</div>",
                clienteNombre, vehiculoInfo
        );

        doc.rellena(htmlDoc);
        documentacion.getDocumentos().add(doc);
        System.out.println("✓ Solicitud de matriculación HTML construida");
    }

    @Override
    public void construyeCertificadoCesion() {
        CertificadoCesion doc = new CertificadoCesion();
        String htmlDoc = String.format(
                "<div class='certificado-cesion'>\n" +
                        "  <h2>Certificado de Cesión</h2>\n" +
                        "  <p><strong>Nuevo propietario:</strong> %s</p>\n" +
                        "  <p><strong>Vehículo:</strong> %s</p>\n" +
                        "  <p><strong>Importe:</strong> $%.2f</p>\n" +
                        "</div>",
                clienteNombre, vehiculoInfo, importe
        );

        doc.rellena(htmlDoc);
        documentacion.getDocumentos().add(doc);
        System.out.println("✓ Certificado de cesión HTML construido");
    }

    @Override
    public void construyeFactura() {
        Factura doc = new Factura();
        double iva = importe * 0.16;
        double total = importe + iva;

        String htmlDoc = String.format(
                "<div class='factura'>\n" +
                        "  <h2>Factura</h2>\n" +
                        "  <p><strong>Cliente:</strong> %s</p>\n" +
                        "  <p><strong>Concepto:</strong> %s</p>\n" +
                        "  <table>\n" +
                        "    <tr><td>Subtotal:</td><td>$%.2f</td></tr>\n" +
                        "    <tr><td>IVA (16%%):</td><td>$%.2f</td></tr>\n" +
                        "    <tr><td><strong>Total:</strong></td><td><strong>$%.2f</strong></td></tr>\n" +
                        "  </table>\n" +
                        "</div>",
                clienteNombre, vehiculoInfo, importe, iva, total
        );

        doc.rellena(htmlDoc);
        documentacion.getDocumentos().add(doc);
        System.out.println("✓ Factura HTML construida");
    }
}
