package org.example.patronesautomovil.model.adapter;


import org.example.patronesautomovil.model.prototype.Documento;
import org.example.patronesautomovil.model.prototype.TipoDocumento;

/**
 * DocumentoPdfAdapter - Patrón ADAPTER
 *
 * Adapta ComponentePdf (interfaz externa) a la interfaz Documento (interfaz del sistema)
 *
 * Permite usar ComponentePdf sin modificar el código existente del Builder y Prototype
 */
public class DocumentoPdfAdapter extends Documento {
    private ComponentePdf componentePdf; // El objeto adaptado (componente externo)

    public DocumentoPdfAdapter(TipoDocumento tipo) {
        super(tipo);
        this.componentePdf = new ComponentePdf();
        System.out.println("[Adapter] DocumentoPdfAdapter creado con ComponentePdf interno");
    }

    /**
     * ADAPTACIÓN: setContenido() → pdfFijaContenido()
     * Traduce la llamada de la interfaz Documento a ComponentePdf
     */
    @Override
    public void rellena(String informacion) {
        this.contenido = informacion;
        // Delega al componente externo usando SU interfaz
        componentePdf.pdfFijaContenido(informacion);
    }

    /**
     * ADAPTACIÓN: visualiza() → pdfPreparaVisualizacion()
     * Traduce la llamada de la interfaz Documento a ComponentePdf
     */
    @Override
    public void visualiza() {
        System.out.println("\n[Adapter] Delegando visualización a ComponentePdf...");
        componentePdf.pdfPreparaVisualizacion();
        componentePdf.pdfTerminaVisualizacion();
    }

    /**
     * ADAPTACIÓN: imprime() → pdfEnviaImpresora()
     * Traduce la llamada de la interfaz Documento a ComponentePdf
     */
    @Override
    public void imprime() {
        System.out.println("\n[Adapter] Delegando impresión a ComponentePdf...");
        componentePdf.pdfEnviaImpresora();
    }

    /**
     * ADAPTACIÓN: generarContenido()
     * Genera el contenido y lo pasa al componente PDF
     */
    @Override
    public String generarContenido(String clienteNombre, String vehiculoInfo, double importe) {
        String contenidoGenerado = switch (tipoDocumento) {
            case ORDEN_PEDIDO -> generarOrdenPedido(clienteNombre, vehiculoInfo, importe);
            case SOLICITUD_MATRICULACION -> generarSolicitudMatriculacion(clienteNombre, vehiculoInfo);
            case CERTIFICADO_CESION -> generarCertificadoCesion(clienteNombre, vehiculoInfo, importe);
            case FACTURA -> generarFactura(clienteNombre, vehiculoInfo, importe);
        };

        // Fijar el contenido en el componente PDF
        componentePdf.pdfFijaContenido(contenidoGenerado);
        return contenidoGenerado;
    }

    // Métodos auxiliares para generar contenido específico en formato PDF

    private String generarOrdenPedido(String clienteNombre, String vehiculoInfo, double importe) {
        return String.format("""
            [PDF-METADATA]
            Document-Type: Purchase Order
            Generated: %s
            [/PDF-METADATA]
            
            [PDF-CONTENT]
            ═══════════════════════════════════════════
                    ORDEN DE PEDIDO (PDF)
            ═══════════════════════════════════════════
            
            Cliente: %s
            Vehículo: %s
            Importe: $%.2f
            
            Este documento ha sido generado en formato PDF
            mediante ComponentePdf (librería externa)
            [/PDF-CONTENT]
            """, java.time.LocalDateTime.now(), clienteNombre, vehiculoInfo, importe);
    }

    private String generarSolicitudMatriculacion(String clienteNombre, String vehiculoInfo) {
        return String.format("""
            [PDF-METADATA]
            Document-Type: Registration Request
            [/PDF-METADATA]
            
            [PDF-CONTENT]
            ═══════════════════════════════════════════
              SOLICITUD DE MATRICULACIÓN (PDF)
            ═══════════════════════════════════════════
            
            Solicitante: %s
            Vehículo: %s
            
            Formato: PDF Profesional
            [/PDF-CONTENT]
            """, clienteNombre, vehiculoInfo);
    }

    private String generarCertificadoCesion(String clienteNombre, String vehiculoInfo, double importe) {
        return String.format("""
            [PDF-METADATA]
            Document-Type: Transfer Certificate
            [/PDF-METADATA]
            
            [PDF-CONTENT]
            ═══════════════════════════════════════════
              CERTIFICADO DE CESIÓN (PDF)
            ═══════════════════════════════════════════
            
            Nuevo Propietario: %s
            Vehículo: %s
            Importe: $%.2f
            
            Certificado en formato PDF de alta calidad
            [/PDF-CONTENT]
            """, clienteNombre, vehiculoInfo, importe);
    }

    private String generarFactura(String clienteNombre, String vehiculoInfo, double importe) {
        double iva = importe * 0.16;
        double total = importe + iva;

        return String.format("""
            [PDF-METADATA]
            Document-Type: Invoice
            Tax-Included: true
            [/PDF-METADATA]
            
            [PDF-CONTENT]
            ═══════════════════════════════════════════
                     FACTURA (PDF)
            ═══════════════════════════════════════════
            
            Cliente: %s
            Concepto: %s
            
            Subtotal:     $%.2f
            IVA (16%%):    $%.2f
            ─────────────────────────
            TOTAL:        $%.2f
            
            Documento PDF oficial
            [/PDF-CONTENT]
            """, clienteNombre, vehiculoInfo, importe, iva, total);
    }

    /**
     * Método adicional para refrescar visualización
     * (Aprovecha funcionalidad extra del ComponentePdf)
     */
    public void refrescarVisualizacion() {
        componentePdf.pdfRefrescaVisualizacion();
    }

    /**
     * Obtiene referencia al componente PDF adaptado
     * (Por si se necesita acceso directo)
     */
    public ComponentePdf getComponentePdf() {
        return componentePdf;
    }
}