package org.example.patronesautomovil.controller;


import org.example.patronesautomovil.database.DocumentoDAO;
import org.example.patronesautomovil.database.ComercialDAO;
import org.example.patronesautomovil.model.prototype.*;
import org.example.patronesautomovil.model.builder.*;
import org.example.patronesautomovil.model.singleton.Comercial;
import org.example.patronesautomovil.factory.builder.*;
import java.sql.SQLException;
import java.util.List;

/**
 * DocumentacionController - Orquesta los patrones Builder, Prototype y Singleton
 */
public class DocumentacionController {
    private DocumentoDAO documentoDAO;
    private ComercialDAO comercialDAO;

    public DocumentacionController() throws SQLException {
        this.documentoDAO = new DocumentoDAO();
        this.comercialDAO = new ComercialDAO();

        // Cargar información del comercial (Singleton) desde BD
        comercialDAO.cargarComercial();
    }

    /**
     * Inicializa la plantilla de documentación en blanco (Singleton + Prototype)
     */
    public void inicializarPlantillaDocumentacion() {
        DocumentacionEnBlanco plantilla = DocumentacionEnBlanco.getInstance();

        // Limpiar plantilla existente
        plantilla.reiniciar();

        // Agregar documentos estándar (prototipos)
        plantilla.incluye(new OrdenPedido());
        plantilla.incluye(new SolicitudMatriculacion());
        plantilla.incluye(new CertificadoCesion());
        plantilla.incluye(new Factura());

        System.out.println("Plantilla de documentación inicializada con " +
                plantilla.cantidadDocumentos() + " documentos");
    }

    /**
     * Genera documentación usando Builder + Prototype
     * @param formato HTML o PDF
     * @param clienteNombre Nombre del cliente
     * @param vehiculoInfo Información del vehículo
     * @param importe Importe de la venta
     * @param incluirFactura Si se incluye factura
     * @param usarAdapter Si true, usa PDF con Adapter (ComponentePdf externo)
     * @return Documentación generada
     */
    public Documentacion generarDocumentacion(FormatoDocumento formato,
                                              String clienteNombre,
                                              String vehiculoInfo,
                                              double importe,
                                              boolean incluirFactura,
                                              boolean usarAdapter) {
        // Seleccionar el builder según el formato
        ConstructorDocumentacion constructor;

        if (formato == FormatoDocumento.HTML) {
            constructor = new ConstructorDocumentacionHtml();
        } else {
            // Si es PDF y se solicita usar Adapter
            if (usarAdapter) {
                constructor = new ConstructorDocumentacionPdfAdapter();
                System.out.println("[Controller] Usando Patrón ADAPTER para PDFs reales");
            } else {
                constructor = new ConstructorDocumentacionPdf();
            }
        }

        // Crear el Director (Vendedor) con el builder
        Vendedor vendedor = new Vendedor(constructor);

        // Generar la documentación
        return vendedor.construyeDocumentacionCompleta(
                clienteNombre, vehiculoInfo, importe, incluirFactura
        );
    }

    /**
     * Versión anterior del método (mantiene compatibilidad)
     */
    public Documentacion generarDocumentacion(FormatoDocumento formato,
                                              String clienteNombre,
                                              String vehiculoInfo,
                                              double importe,
                                              boolean incluirFactura) {
        return generarDocumentacion(formato, clienteNombre, vehiculoInfo, importe, incluirFactura, false);
    }

    /**
     * Genera documentación usando Prototype (clonación de plantilla)
     * @param clienteNombre Nombre del cliente
     * @param vehiculoInfo Información del vehículo
     * @param importe Importe de la venta
     * @return Documentación del cliente
     */
    public DocumentacionCliente generarDocumentacionDesdePrototipo(
            String clienteNombre, String vehiculoInfo, double importe) {

        return new DocumentacionCliente(clienteNombre, vehiculoInfo, importe);
    }

    /**
     * Guarda documentación en la base de datos
     */
    public boolean guardarDocumentacion(String pedidoId, Documentacion documentacion,
                                        FormatoDocumento formato) throws SQLException {
        return documentoDAO.guardarDocumentacion(pedidoId, documentacion, formato);
    }

    /**
     * Obtiene documentos de un pedido
     */
    public List<Documento> obtenerDocumentosPorPedido(String pedidoId) throws SQLException {
        return documentoDAO.obtenerDocumentosPorPedido(pedidoId);
    }

    /**
     * Obtiene la información del comercial (Singleton)
     */
    public Comercial obtenerComercial() {
        return comercialDAO.obtenerComercial();
    }

    /**
     * Actualiza la información del comercial
     */
    public boolean actualizarComercial(Comercial comercial) throws SQLException {
        return comercialDAO.actualizarComercial(comercial);
    }

    /**
     * Obtiene la plantilla de documentación en blanco (Singleton)
     */
    public DocumentacionEnBlanco obtenerPlantilla() {
        return DocumentacionEnBlanco.getInstance();
    }
}