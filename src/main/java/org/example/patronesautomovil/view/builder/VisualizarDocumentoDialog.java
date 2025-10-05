package org.example.patronesautomovil.view.builder;


import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import org.example.patronesautomovil.model.prototype.*;
import org.example.patronesautomovil.model.builder.*;
import org.example.patronesautomovil.model.singleton.Comercial;

import java.util.List;

/**
 * Diálogo para visualizar documentación generada
 */
public class VisualizarDocumentoDialog extends Dialog<Void> {
    private Documentacion documentacion;
    private FormatoDocumento formato;
    private TextArea txtContenido;
    private ComboBox<String> comboDocumentos;

    public VisualizarDocumentoDialog(Documentacion documentacion, FormatoDocumento formato) {
        this.documentacion = documentacion;
        this.formato = formato;
        inicializarUI();
        cargarDocumentos();
    }

    private void inicializarUI() {
        setTitle("Visualizar Documentacion Generada");
        setHeaderText("Formato: " + formato.toString() + " | Total: " +
                documentacion.cantidadDocumentos() + " documentos");

        VBox content = new VBox(15);
        content.setPadding(new Insets(20));
        content.setPrefWidth(700);
        content.setPrefHeight(600);

        // Selector de documento
        HBox selectorBox = new HBox(10);
        selectorBox.setAlignment(javafx.geometry.Pos.CENTER_LEFT);

        Label lblSelector = new Label("Documento:");
        lblSelector.setStyle("-fx-font-weight: bold;");

        comboDocumentos = new ComboBox<>();
        comboDocumentos.setPrefWidth(300);
        comboDocumentos.setOnAction(e -> mostrarDocumentoSeleccionado());

        Button btnVerTodos = new Button("Ver Todos");
        btnVerTodos.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");
        btnVerTodos.setOnAction(e -> mostrarTodosLosDocumentos());

        selectorBox.getChildren().addAll(lblSelector, comboDocumentos, btnVerTodos);

        // Área de contenido
        txtContenido = new TextArea();
        txtContenido.setEditable(false);
        txtContenido.setWrapText(true);
        txtContenido.setStyle("-fx-font-family: 'Courier New', monospace; -fx-font-size: 12px;");
        VBox.setVgrow(txtContenido, Priority.ALWAYS);

        // Botones de acción
        HBox botonesBox = new HBox(10);
        botonesBox.setAlignment(javafx.geometry.Pos.CENTER);

        Button btnGuardar = new Button("Guardar como " + formato.getExtension());
        btnGuardar.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-padding: 10 20;");
        btnGuardar.setOnAction(e -> guardarArchivo());

        Button btnImprimir = new Button("Imprimir");
        btnImprimir.setStyle("-fx-background-color: #9b59b6; -fx-text-fill: white; -fx-padding: 10 20;");
        btnImprimir.setOnAction(e -> imprimirDocumento());

        botonesBox.getChildren().addAll(btnGuardar, btnImprimir);

        // Info del comercial (Singleton)
        VBox infoComercial = crearInfoComercial();

        content.getChildren().addAll(selectorBox, txtContenido, botonesBox, infoComercial);

        getDialogPane().setContent(content);
        getDialogPane().getButtonTypes().add(ButtonType.CLOSE);
    }

    private void cargarDocumentos() {
        List<Documento> docs = documentacion.getDocumentos();

        for (int i = 0; i < docs.size(); i++) {
            Documento doc = docs.get(i);
            comboDocumentos.getItems().add((i + 1) + ". " + doc.getTipoDocumento().getDescripcion());
        }

        if (!docs.isEmpty()) {
            comboDocumentos.getSelectionModel().selectFirst();
            mostrarDocumentoSeleccionado();
        }
    }

    private void mostrarDocumentoSeleccionado() {
        int index = comboDocumentos.getSelectionModel().getSelectedIndex();

        if (index >= 0 && index < documentacion.getDocumentos().size()) {
            Documento doc = documentacion.getDocumentos().get(index);

            StringBuilder sb = new StringBuilder();
            sb.append("╔════════════════════════════════════════════════════════╗\n");
            sb.append("║ ").append(doc.getTipoDocumento().getDescripcion().toUpperCase());
            sb.append(" ".repeat(Math.max(0, 54 - doc.getTipoDocumento().getDescripcion().length())));
            sb.append("║\n");
            sb.append("╚════════════════════════════════════════════════════════╝\n\n");
            sb.append(doc.getContenido());

            txtContenido.setText(sb.toString());
        }
    }

    private void mostrarTodosLosDocumentos() {
        StringBuilder sb = new StringBuilder();

        sb.append("╔════════════════════════════════════════════════════════╗\n");
        sb.append("║          DOCUMENTACION COMPLETA - ").append(formato).append("\n");
        sb.append("╚════════════════════════════════════════════════════════╝\n\n");

        int contador = 1;
        for (Documento doc : documentacion.getDocumentos()) {
            sb.append("\n");
            sb.append("═══════════════════════════════════════════════════════\n");
            sb.append(contador++).append(". ").append(doc.getTipoDocumento().getDescripcion().toUpperCase()).append("\n");
            sb.append("═══════════════════════════════════════════════════════\n\n");
            sb.append(doc.getContenido()).append("\n\n");
        }

        txtContenido.setText(sb.toString());
        comboDocumentos.getSelectionModel().clearSelection();
    }

    private VBox crearInfoComercial() {
        VBox box = new VBox(5);
        box.setStyle("-fx-background-color: #ecf0f1; -fx-padding: 10; -fx-background-radius: 5;");

        // Obtener información del Singleton
        Comercial comercial = Comercial.getInstance();

        Label lblTitulo = new Label("Informacion del Comercial (Singleton):");
        lblTitulo.setStyle("-fx-font-weight: bold; -fx-font-size: 11px;");

        Label lblComercial = new Label(comercial.toString());
        lblComercial.setStyle("-fx-font-size: 10px; -fx-text-fill: #7f8c8d;");

        box.getChildren().addAll(lblTitulo, lblComercial);
        return box;
    }

    private void guardarArchivo() {
        javafx.stage.FileChooser fileChooser = new javafx.stage.FileChooser();
        fileChooser.setTitle("Guardar Documentación");

        String extension = formato.getExtension();
        String descripcion = formato.getDescripcion();

        fileChooser.getExtensionFilters().add(
                new javafx.stage.FileChooser.ExtensionFilter(
                        descripcion + " (*" + extension + ")",
                        "*" + extension
                )
        );

        fileChooser.setInitialFileName("documentacion_vehiculo" + extension);

        java.io.File archivo = fileChooser.showSaveDialog(getDialogPane().getScene().getWindow());

        if (archivo != null) {
            try {
                if (formato == FormatoDocumento.HTML) {
                    // Generar HTML
                    String contenidoHtml = generarHtmlCompleto();
                    java.nio.file.Files.writeString(
                            archivo.toPath(),
                            contenidoHtml,
                            java.nio.charset.StandardCharsets.UTF_8
                    );
                } else {
                    // Generar PDF REAL con iText
                    org.example.patronesautomovil.util.PdfGenerator.generarPdfReal(
                            documentacion,
                            archivo
                    );
                }

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Archivo Guardado");
                alert.setContentText("Documentación guardada en:\n" + archivo.getAbsolutePath());
                alert.showAndWait();

            } catch (Exception e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error al Guardar");
                alert.setContentText("No se pudo guardar el archivo:\n" + e.getMessage());
                e.printStackTrace();
                alert.showAndWait();
            }
        }
    }

    /**
     * Genera el contenido completo según el formato
     */
    private String generarContenidoCompleto() {
        if (formato == FormatoDocumento.HTML) {
            return generarHtmlCompleto();
        } else {
            return generarPdfSimulado();
        }
    }

    /**
     * Genera archivo HTML completo con estilos
     */
    private String generarHtmlCompleto() {
        StringBuilder html = new StringBuilder();

        html.append("<!DOCTYPE html>\n");
        html.append("<html lang='es'>\n");
        html.append("<head>\n");
        html.append("  <meta charset='UTF-8'>\n");
        html.append("  <meta name='viewport' content='width=device-width, initial-scale=1.0'>\n");
        html.append("  <title>Documentación de Venta de Vehículo</title>\n");
        html.append("  <style>\n");
        html.append("    * { margin: 0; padding: 0; box-sizing: border-box; }\n");
        html.append("    body { font-family: 'Segoe UI', Arial, sans-serif; background: #f5f5f5; padding: 40px; }\n");
        html.append("    .container { max-width: 900px; margin: 0 auto; background: white; padding: 40px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }\n");
        html.append("    h1 { color: #2c3e50; border-bottom: 3px solid #3498db; padding-bottom: 10px; margin-bottom: 30px; }\n");
        html.append("    .documento { border: 1px solid #ddd; padding: 25px; margin: 25px 0; background: #fafafa; border-radius: 5px; }\n");
        html.append("    .documento h2 { color: #3498db; margin-bottom: 15px; font-size: 20px; }\n");
        html.append("    .documento pre { background: white; padding: 15px; border-left: 4px solid #3498db; white-space: pre-wrap; font-family: 'Courier New', monospace; }\n");
        html.append("    .footer { margin-top: 40px; text-align: center; color: #7f8c8d; font-size: 12px; }\n");
        html.append("    @media print { body { background: white; padding: 0; } .container { box-shadow: none; } }\n");
        html.append("  </style>\n");
        html.append("</head>\n");
        html.append("<body>\n");
        html.append("  <div class='container'>\n");
        html.append("    <h1>Documentación de Venta de Vehículo</h1>\n");

        // Agregar información del comercial
        org.example.patronesautomovil.model.singleton.Comercial comercial =
                org.example.patronesautomovil.model.singleton.Comercial.getInstance();

        html.append("    <div style='background: #ecf0f1; padding: 15px; margin-bottom: 30px; border-radius: 5px;'>\n");
        html.append("      <strong>").append(comercial.getNombre()).append("</strong><br>\n");
        html.append("      ").append(comercial.getDireccion()).append("<br>\n");
        html.append("      Tel: ").append(comercial.getTelefono()).append(" | Email: ").append(comercial.getEmail()).append("\n");
        html.append("    </div>\n");

        // Agregar cada documento
        for (org.example.patronesautomovil.model.prototype.Documento doc : documentacion.getDocumentos()) {
            html.append("    <div class='documento'>\n");
            html.append("      <h2>").append(doc.getTipoDocumento().getIcono()).append(" ");
            html.append(doc.getTipoDocumento().getDescripcion()).append("</h2>\n");
            html.append("      <pre>").append(escapeHtml(doc.getContenido())).append("</pre>\n");
            html.append("    </div>\n");
        }

        html.append("    <div class='footer'>\n");
        html.append("      <p>Documento generado automáticamente - ").append(java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))).append("</p>\n");
        html.append("      <p>Sistema de Venta de Vehículos - Patrón Builder</p>\n");
        html.append("    </div>\n");
        html.append("  </div>\n");
        html.append("</body>\n");
        html.append("</html>");

        return html.toString();
    }

    /**
     * Genera archivo PDF simulado (formato texto plano con marcadores PDF)
     */
    private String generarPdfSimulado() {
        StringBuilder pdf = new StringBuilder();

        pdf.append("%PDF-1.4\n");
        pdf.append("%Simulación de PDF - Sistema de Venta de Vehículos\n\n");

        // Metadata
        org.example.patronesautomovil.model.singleton.Comercial comercial =
                org.example.patronesautomovil.model.singleton.Comercial.getInstance();

        pdf.append("[PDF-METADATA]\n");
        pdf.append("Title: Documentación de Venta de Vehículo\n");
        pdf.append("Author: ").append(comercial.getNombre()).append("\n");
        pdf.append("Creator: Sistema de Venta de Vehículos\n");
        pdf.append("Producer: Patrón Builder + Adapter\n");
        pdf.append("CreationDate: ").append(java.time.LocalDateTime.now()).append("\n");
        pdf.append("[/PDF-METADATA]\n\n");

        // Header
        pdf.append("═══════════════════════════════════════════════════════════\n");
        pdf.append("           DOCUMENTACIÓN DE VENTA DE VEHÍCULO\n");
        pdf.append("═══════════════════════════════════════════════════════════\n\n");

        pdf.append(comercial.getNombre()).append("\n");
        pdf.append(comercial.getDireccion()).append("\n");
        pdf.append("Tel: ").append(comercial.getTelefono()).append(" | Email: ").append(comercial.getEmail()).append("\n\n");

        // Documentos
        int pageNum = 1;
        for (org.example.patronesautomovil.model.prototype.Documento doc : documentacion.getDocumentos()) {
            pdf.append("\n[PAGE-").append(pageNum++).append("]\n");
            pdf.append("───────────────────────────────────────────────────────────\n");
            pdf.append(doc.getTipoDocumento().getDescripcion().toUpperCase()).append("\n");
            pdf.append("───────────────────────────────────────────────────────────\n\n");
            pdf.append(doc.getContenido()).append("\n");
            pdf.append("[/PAGE]\n\n");
        }

        // Footer
        pdf.append("\n═══════════════════════════════════════════════════════════\n");
        pdf.append("Documento generado: ").append(java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))).append("\n");
        pdf.append("Total de páginas: ").append(documentacion.cantidadDocumentos()).append("\n");
        pdf.append("═══════════════════════════════════════════════════════════\n");
        pdf.append("%%EOF");

        return pdf.toString();
    }

    /**
     * Escapa caracteres especiales HTML
     */
    private String escapeHtml(String texto) {
        if (texto == null) return "";
        return texto
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }

    private void imprimirDocumento() {
        // Imprimir todos los documentos en consola
        System.out.println("\n" + "=".repeat(60));
        System.out.println("IMPRIMIENDO DOCUMENTACION - " + formato);
        System.out.println("=".repeat(60));

        for (Documento doc : documentacion.getDocumentos()) {
            doc.imprime();
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Imprimir");
        alert.setContentText("Documentos enviados a la consola/impresora");
        alert.showAndWait();
    }
}