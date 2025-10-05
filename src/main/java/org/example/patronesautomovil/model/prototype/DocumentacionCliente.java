package org.example.patronesautomovil.model.prototype;


import java.util.ArrayList;

/**
 * DocumentacionCliente - Usa el patrón Prototype
 * Crea documentación para un cliente clonando la plantilla en blanco
 */
public class DocumentacionCliente extends Documentacion {
    private String clienteNombre;
    private String vehiculoInfo;
    private double importe;

    /**
     * Constructor que clona los documentos de la plantilla en blanco
     */
    public DocumentacionCliente(String clienteNombre, String vehiculoInfo, double importe) {
        super();
        this.clienteNombre = clienteNombre;
        this.vehiculoInfo = vehiculoInfo;
        this.importe = importe;

        // Obtener la plantilla en blanco (Singleton)
        DocumentacionEnBlanco plantilla = DocumentacionEnBlanco.getInstance();

        // Clonar cada documento de la plantilla (Prototype)
        this.documentos = new ArrayList<>();
        for (Documento docEnBlanco : plantilla.getDocumentos()) {
            // Duplicar el documento usando el patrón Prototype
            Documento docClonado = docEnBlanco.duplica();

            // Rellenar el documento clonado con la información del cliente
            String contenido = docClonado.generarContenido(clienteNombre, vehiculoInfo, importe);
            docClonado.rellena(contenido);

            this.documentos.add(docClonado);
        }

        System.out.println("Documentación generada para: " + clienteNombre +
                " (" + documentos.size() + " documentos)");
    }

    /**
     * Visualiza todos los documentos generados
     */
    public void visualiza() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║  DOCUMENTACIÓN COMPLETA DEL CLIENTE        ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println("Cliente: " + clienteNombre);
        System.out.println("Total de documentos: " + documentos.size());
        System.out.println();

        for (Documento doc : documentos) {
            doc.visualiza();
            System.out.println();
        }
    }

    /**
     * Imprime todos los documentos
     */
    public void imprimeTodo() {
        System.out.println("Imprimiendo documentación completa para: " + clienteNombre);
        for (Documento doc : documentos) {
            doc.imprime();
        }
    }

    // Getters
    public String getClienteNombre() { return clienteNombre; }
    public String getVehiculoInfo() { return vehiculoInfo; }
    public double getImporte() { return importe; }
}
