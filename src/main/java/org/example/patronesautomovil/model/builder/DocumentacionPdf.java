package org.example.patronesautomovil.model.builder;


import org.example.patronesautomovil.model.prototype.Documentacion;

/**
 * DocumentacionPdf - Product del patrón Builder
 * Representa una documentación en formato PDF (simulado como texto)
 */
public class DocumentacionPdf extends Documentacion {

    public DocumentacionPdf() {
        super();
    }

    /**
     * Agrega un documento en formato PDF
     */
    public void agregaDocumento(String documento) {
        // Solo acepta documentos que empiecen con tag PDF
        if (documento.trim().startsWith("<pdf>")) {
            System.out.println("Documento PDF agregado");
        }
    }

    /**
     * Imprime toda la documentación PDF
     */
    public void imprime() {
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║      DOCUMENTACIÓN EN FORMATO PDF          ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println("Total de documentos: " + documentos.size());
        System.out.println();

        for (var doc : documentos) {
            System.out.println("┌─────────────────────────────────────┐");
            System.out.println("│ " + doc.getTipoDocumento());
            System.out.println("└─────────────────────────────────────┘");
            System.out.println(doc.getContenido());
            System.out.println();
        }
    }

    /**
     * Genera el contenido PDF simulado
     */
    public String generarPdfSimulado() {
        StringBuilder pdf = new StringBuilder();
        pdf.append("<pdf>\n");
        pdf.append("<metadata>\n");
        pdf.append("  <title>Documentación de Venta de Vehículo</title>\n");
        pdf.append("  <author>AutoVentas Premium</author>\n");
        pdf.append("  <format>PDF/A-1b</format>\n");
        pdf.append("</metadata>\n\n");

        for (var doc : documentos) {
            pdf.append("<page>\n");
            pdf.append("  <header>").append(doc.getTipoDocumento()).append("</header>\n");
            pdf.append("  <content>\n");
            pdf.append("    ").append(doc.getContenido().replace("\n", "\n    ")).append("\n");
            pdf.append("  </content>\n");
            pdf.append("</page>\n\n");
        }

        pdf.append("</pdf>");

        return pdf.toString();
    }
}