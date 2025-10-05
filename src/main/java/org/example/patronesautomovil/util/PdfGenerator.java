// src/main/java/org/example/patronesautomovil/util/PdfGenerator.java
package org.example.patronesautomovil.util;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.LineSeparator;  // ← AGREGAR ESTA LÍNEA


import org.example.patronesautomovil.model.prototype.Documentacion;
import org.example.patronesautomovil.model.prototype.Documento;
import org.example.patronesautomovil.model.singleton.Comercial;

import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * PdfGenerator - Utilidad para generar PDFs reales usando iText 5
 */
public class PdfGenerator {

    /**
     * Genera un archivo PDF real a partir de la documentación
     */
    public static void generarPdfReal(Documentacion documentacion, File archivo) throws Exception {
        Document document = new Document();
        PdfWriter.getInstance(document, new FileOutputStream(archivo));
        document.open();

        // Fuentes
        Font fontTitulo = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
        Font fontSubtitulo = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD, BaseColor.BLUE);
        Font fontNormal = new Font(Font.FontFamily.HELVETICA, 10);
        Font fontPequena = new Font(Font.FontFamily.HELVETICA, 8, Font.NORMAL, BaseColor.GRAY);

        // Header del comercial
        Comercial comercial = Comercial.getInstance();

        Paragraph header = new Paragraph();
        header.add(new Chunk(comercial.getNombre() + "\n", fontTitulo));
        header.add(new Chunk(comercial.getDireccion() + "\n", fontPequena));
        header.add(new Chunk("Tel: " + comercial.getTelefono() + " | Email: " + comercial.getEmail() + "\n\n", fontPequena));
        header.setAlignment(Element.ALIGN_CENTER);
        document.add(header);

        // Título principal
        Paragraph titulo = new Paragraph("DOCUMENTACIÓN DE VENTA DE VEHÍCULO\n\n", fontTitulo);
        titulo.setAlignment(Element.ALIGN_CENTER);
        document.add(titulo);

        // Línea separadora
        LineSeparator line = new LineSeparator();
        document.add(new Chunk(line));
        document.add(Chunk.NEWLINE);

        // Agregar cada documento
        for (Documento doc : documentacion.getDocumentos()) {
            // Título del documento
            Paragraph tituloDoc = new Paragraph(
                    doc.getTipoDocumento().getIcono() + " " + doc.getTipoDocumento().getDescripcion() + "\n\n",
                    fontSubtitulo
            );
            document.add(tituloDoc);

            // Contenido del documento
            Paragraph contenido = new Paragraph(doc.getContenido() + "\n\n", fontNormal);
            document.add(contenido);

            // Línea separadora
            document.add(new Chunk(line));
            document.add(Chunk.NEWLINE);
        }

        // Footer
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        Paragraph footer = new Paragraph();
        footer.add(new Chunk("\nDocumento generado automáticamente\n", fontPequena));
        footer.add(new Chunk(LocalDateTime.now().format(formatter), fontPequena));
        footer.setAlignment(Element.ALIGN_CENTER);
        document.add(footer);

        document.close();
    }
}