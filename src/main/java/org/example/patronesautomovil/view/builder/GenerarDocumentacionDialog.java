package org.example.patronesautomovil.view.builder;


import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import org.example.patronesautomovil.controller.DocumentacionController;
import org.example.patronesautomovil.model.factorymethod.*;
import org.example.patronesautomovil.model.builder.*;
import org.example.patronesautomovil.model.prototype.*;

import java.sql.SQLException;

public class GenerarDocumentacionDialog extends Dialog<Void> {
    private Pedido pedido;
    private Cliente cliente;
    private DocumentacionController controller;
    private ComboBox<FormatoDocumento> comboFormato;
    private CheckBox chkFactura;
    private TextArea txtVistaPrevia;

    public GenerarDocumentacionDialog(Pedido pedido, Cliente cliente) {
        this.pedido = pedido;
        this.cliente = cliente;

        try {
            this.controller = new DocumentacionController();
            controller.inicializarPlantillaDocumentacion();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        inicializarUI();
    }

    private void inicializarUI() {
        setTitle("Generar Documentacion del Pedido");
        setHeaderText("Patron Builder + Prototype + Singleton");

        VBox content = new VBox(15);
        content.setPadding(new Insets(20));
        content.setPrefWidth(600);

        // Información del pedido
        VBox infoPedido = new VBox(5);
        infoPedido.setStyle("-fx-background-color: #ecf0f1; -fx-padding: 10; -fx-background-radius: 5;");
        infoPedido.getChildren().addAll(
                new Label("Cliente: " + cliente.getNombreCompleto()),
                new Label("Tipo: " + pedido.getTipoPago()),
                new Label("Importe: $" + String.format("%,.2f", pedido.getImporte()))
        );

        // Selección de formato
        HBox formatoBox = new HBox(10);
        formatoBox.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        comboFormato = new ComboBox<>();
        comboFormato.getItems().addAll(FormatoDocumento.values());
        comboFormato.setValue(FormatoDocumento.HTML);
        formatoBox.getChildren().addAll(new Label("Formato:"), comboFormato);

        // Opción de factura
        chkFactura = new CheckBox("Incluir Factura");
        chkFactura.setSelected(true);

        // Botón generar
        Button btnGenerar = new Button("Generar Documentacion");
        btnGenerar.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; " +
                "-fx-font-size: 14px; -fx-padding: 10 20;");
        btnGenerar.setOnAction(e -> generarDocumentacion());

        // Vista previa
        Label lblPrevia = new Label("Vista Previa:");
        txtVistaPrevia = new TextArea();
        txtVistaPrevia.setEditable(false);
        txtVistaPrevia.setPrefRowCount(15);
        txtVistaPrevia.setStyle("-fx-font-family: monospace;");

        content.getChildren().addAll(
                infoPedido,
                new Separator(),
                formatoBox,
                chkFactura,
                btnGenerar,
                new Separator(),
                lblPrevia,
                txtVistaPrevia
        );

        getDialogPane().setContent(content);
        getDialogPane().getButtonTypes().add(ButtonType.CLOSE);
    }

    private void generarDocumentacion() {
        try {
            String vehiculoInfo = "Vehiculo ID: " + pedido.getVehiculoId();

            // Generar documentación usando Builder
            Documentacion docs = controller.generarDocumentacion(
                    comboFormato.getValue(),
                    cliente.getNombreCompleto(),
                    vehiculoInfo,
                    pedido.getImporte(),
                    chkFactura.isSelected()
            );

            // Guardar en BD
            controller.guardarDocumentacion(pedido.getId(), docs, comboFormato.getValue());

            // Mostrar vista previa
            StringBuilder preview = new StringBuilder();
            preview.append("=== DOCUMENTACION GENERADA ===\n\n");
            preview.append("Formato: ").append(comboFormato.getValue()).append("\n");
            preview.append("Total documentos: ").append(docs.cantidadDocumentos()).append("\n\n");

            for (Documento doc : docs.getDocumentos()) {
                preview.append("--- ").append(doc.getTipoDocumento()).append(" ---\n");
                preview.append(doc.getContenido()).append("\n\n");
            }

            txtVistaPrevia.setText(preview.toString());

            mostrarExito("Documentacion generada y guardada correctamente");

        } catch (SQLException e) {
            mostrarError("Error al generar documentacion: " + e.getMessage());
        }
    }

    private void mostrarExito(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}