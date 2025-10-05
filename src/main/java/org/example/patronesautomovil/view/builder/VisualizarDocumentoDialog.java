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
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Guardar Archivo");
        alert.setHeaderText("Funcionalidad de guardado");
        alert.setContentText("Aqui se implementaria la logica para guardar el archivo " +
                formato.getExtension() + " en el disco.");
        alert.showAndWait();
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