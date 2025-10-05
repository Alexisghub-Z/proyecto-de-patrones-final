package org.example.patronesautomovil.model.prototype;


/**
 * DocumentacionEnBlanco - Patrón Singleton + Prototype
 * Mantiene UNA SOLA instancia de documentación en blanco
 * que sirve como plantilla para clonar documentos
 */
public class DocumentacionEnBlanco extends Documentacion {
    private static DocumentacionEnBlanco instance = null;

    private DocumentacionEnBlanco() {
        super();
    }

    /**
     * Método Instance - Patrón Singleton
     * Asegura que solo existe una instancia de documentación en blanco
     */
    public static DocumentacionEnBlanco getInstance() {
        if (instance == null) {
            instance = new DocumentacionEnBlanco();
        }
        return instance;
    }

    /**
     * Incluye un documento en la plantilla en blanco
     */
    public void incluye(Documento doc) {
        if (!documentos.contains(doc)) {
            documentos.add(doc);
            System.out.println("Documento incluido en plantilla: " + doc.getTipoDocumento());
        }
    }

    /**
     * Excluye un documento de la plantilla en blanco
     */
    public void excluye(Documento doc) {
        documentos.remove(doc);
        System.out.println("Documento excluido de plantilla: " + doc.getTipoDocumento());
    }

    /**
     * Reinicia la plantilla eliminando todos los documentos
     */
    public void reiniciar() {
        documentos.clear();
        System.out.println("Plantilla de documentación reiniciada");
    }

    /**
     * Muestra la configuración actual de la plantilla
     */
    public void mostrarPlantilla() {
        System.out.println("=== PLANTILLA DE DOCUMENTACIÓN EN BLANCO ===");
        System.out.println("Documentos configurados: " + documentos.size());
        for (Documento doc : documentos) {
            System.out.println("  - " + doc.getTipoDocumento());
        }
    }
}