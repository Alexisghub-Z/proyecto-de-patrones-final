package org.example.patronesautomovil.model.builder;

import org.example.patronesautomovil.model.prototype.Documentacion;

/**
 * DocumentacionHtml - Product del patrón Builder
 * Representa una documentación en formato HTML
 */
public class DocumentacionHtml extends Documentacion {

    public DocumentacionHtml() {
        super();
    }

    /**
     * Agrega un documento en formato HTML
     */
    public void agregaDocumento(String documento) {
        // Solo acepta documentos que empiecen con tag HTML
        if (documento.trim().startsWith("<")) {
            System.out.println("Documento HTML agregado");
        }
    }

    /**
     * Imprime toda la documentación HTML
     */
    public void imprime() {
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║      DOCUMENTACIÓN EN FORMATO HTML         ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println("Total de documentos: " + documentos.size());
        System.out.println();

        for (var doc : documentos) {
            System.out.println("<div class='documento'>");
            System.out.println(doc.getContenido());
            System.out.println("</div>");
            System.out.println();
        }
    }

    /**
     * Genera el HTML completo
     */
    public String generarHtmlCompleto() {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n");
        html.append("<html lang='es'>\n");
        html.append("<head>\n");
        html.append("  <meta charset='UTF-8'>\n");
        html.append("  <title>Documentación de Venta</title>\n");
        html.append("  <style>\n");
        html.append("    body { font-family: Arial, sans-serif; margin: 40px; }\n");
        html.append("    .documento { border: 1px solid #ccc; padding: 20px; margin: 20px 0; }\n");
        html.append("    h2 { color: #2c3e50; }\n");
        html.append("    .info { background: #ecf0f1; padding: 10px; margin: 10px 0; }\n");
        html.append("  </style>\n");
        html.append("</head>\n");
        html.append("<body>\n");
        html.append("  <h1>Documentación de Venta de Vehículo</h1>\n");

        for (var doc : documentos) {
            html.append("  <div class='documento'>\n");
            html.append("    <h2>").append(doc.getTipoDocumento()).append("</h2>\n");
            html.append("    <div class='info'>\n");
            html.append("      <pre>").append(doc.getContenido()).append("</pre>\n");
            html.append("    </div>\n");
            html.append("  </div>\n");
        }

        html.append("</body>\n");
        html.append("</html>");

        return html.toString();
    }
}

