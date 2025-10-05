// src/main/java/org/example/patronesautomovil/model/adapter/ComponentePdf.java
package org.example.patronesautomovil.model.adapter;

/**
 * ComponentePdf - Simula una librería externa de generación de PDFs
 * Tiene una interfaz DIFERENTE a la interfaz Documento del sistema
 *
 * Métodos con nomenclatura específica (prefijo 'pdf')
 */
public class ComponentePdf {
    protected String contenido;

    /**
     * Método de la librería externa para establecer contenido
     * (Diferente a setContenido() de Documento)
     */
    public void pdfFijaContenido(String contenido) {
        this.contenido = contenido;
        System.out.println("[ComponentePdf] Contenido fijado en memoria PDF");
    }

    /**
     * Método de la librería externa para preparar visualización
     * (Diferente a dibuja() de Documento)
     */
    public void pdfPreparaVisualizacion() {
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║         VISUALIZACIÓN PDF                  ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println("Iniciando renderizado PDF...");
        System.out.println(contenido);
        System.out.println("Renderizado PDF completado.");
    }

    /**
     * Método de la librería externa para refrescar visualización
     */
    public void pdfRefrescaVisualizacion() {
        System.out.println("[ComponentePdf] Refrescando visualización PDF...");
        pdfPreparaVisualizacion();
    }

    /**
     * Método de la librería externa para enviar a impresora
     * (Diferente a imprime() de Documento)
     */
    public void pdfEnviaImpresora() {
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║         IMPRIMIENDO PDF                    ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println("Preparando documento PDF para impresión...");
        System.out.println("Enviando a cola de impresión: " + contenido.substring(0, Math.min(50, contenido.length())) + "...");
        System.out.println("Documento PDF enviado a impresora correctamente");
    }

    /**
     * Método adicional de la librería para finalizar documento
     */
    public void pdfTerminaVisualizacion() {
        System.out.println("[ComponentePdf] Cerrando visualización PDF");
    }

    /**
     * Obtiene el contenido actual
     */
    public String pdfObtieneContenido() {
        return contenido;
    }
}