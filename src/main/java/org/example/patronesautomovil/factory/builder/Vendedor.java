package org.example.patronesautomovil.factory.builder;


import org.example.patronesautomovil.model.prototype.Documentacion;

/**
 * Vendedor - Director del patrón Builder
 * Orquesta la construcción de documentación usando el constructor
 */
public class Vendedor {
    private ConstructorDocumentacion constructor;

    public Vendedor(ConstructorDocumentacion constructor) {
        this.constructor = constructor;
    }

    /**
     * Construye un paquete completo de documentación
     * @param clienteNombre Nombre del cliente
     * @param vehiculoInfo Información del vehículo
     * @param importe Importe de la venta
     * @param incluirFactura Si se debe incluir factura
     * @return Documentación completa
     */
    public Documentacion construyeDocumentacionCompleta(String clienteNombre,
                                                        String vehiculoInfo,
                                                        double importe,
                                                        boolean incluirFactura) {
        System.out.println("\n=== INICIANDO CONSTRUCCIÓN DE DOCUMENTACIÓN ===");
        System.out.println("Cliente: " + clienteNombre);
        System.out.println("Vehículo: " + vehiculoInfo);
        System.out.println("Importe: $" + importe);
        System.out.println();

        constructor.setDatosCliente(clienteNombre, vehiculoInfo, importe);

        // Documentos obligatorios
        constructor.construyeSolicitudPedido();
        constructor.construyeSolicitudMatriculacion();
        constructor.construyeCertificadoCesion();

        // Documento opcional
        if (incluirFactura) {
            constructor.construyeFactura();
        }

        Documentacion resultado = constructor.resultado();
        System.out.println("\n✓ Documentación completa: " + resultado.cantidadDocumentos() + " documentos");
        System.out.println("===============================================\n");

        return resultado;
    }

    /**
     * Construye solo documentación básica (sin factura)
     */
    public Documentacion construyeDocumentacionBasica(String clienteNombre,
                                                      String vehiculoInfo,
                                                      double importe) {
        return construyeDocumentacionCompleta(clienteNombre, vehiculoInfo, importe, false);
    }

    public void setConstructor(ConstructorDocumentacion constructor) {
        this.constructor = constructor;
    }
}
