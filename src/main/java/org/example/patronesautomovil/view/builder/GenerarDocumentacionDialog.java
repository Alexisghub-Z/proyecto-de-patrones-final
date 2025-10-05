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
    private CheckBox chkUsarAdapter;
    private TextArea txtVistaPrevia;
    private Documentacion documentacionGenerada;
    private Button btnVisualizar;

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
        setHeaderText("Patron Builder + Prototype + Singleton + Adapter");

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

        // Opción para usar Adapter
        chkUsarAdapter = new CheckBox("Usar PDF Real (Patron Adapter)");
        chkUsarAdapter.setSelected(false);
        chkUsarAdapter.setStyle("-fx-font-weight: bold; -fx-text-fill: #9b59b6;");

        Label lblAdapter = new Label("Integra ComponentePdf externo mediante Adapter");
        lblAdapter.setStyle("-fx-font-size: 10px; -fx-text-fill: #7f8c8d;");

        VBox adapterBox = new VBox(5);
        adapterBox.getChildren().addAll(chkUsarAdapter, lblAdapter);

        // Botones de acción
        Button btnGenerar = new Button("Generar Documentacion");
        btnGenerar.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; " +
                "-fx-font-size: 14px; -fx-padding: 10 20; -fx-cursor: hand;");
        btnGenerar.setOnAction(e -> generarDocumentacion());

        btnVisualizar = new Button("Ver y Descargar");
        btnVisualizar.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; " +
                "-fx-font-size: 14px; -fx-padding: 10 20; -fx-cursor: hand;");
        btnVisualizar.setDisable(true);
        btnVisualizar.setOnAction(e -> abrirVisualizador());

        HBox botonesBox = new HBox(10);
        botonesBox.setAlignment(javafx.geometry.Pos.CENTER);
        botonesBox.getChildren().addAll(btnGenerar, btnVisualizar);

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
                adapterBox,
                botonesBox,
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
            boolean usarAdapter = chkUsarAdapter.isSelected();

            documentacionGenerada = controller.generarDocumentacion(
                    comboFormato.getValue(),
                    cliente.getNombreCompleto(),
                    vehiculoInfo,
                    pedido.getImporte(),
                    chkFactura.isSelected(),
                    usarAdapter
            );

            controller.guardarDocumentacion(pedido.getId(), documentacionGenerada, comboFormato.getValue());

            StringBuilder preview = new StringBuilder();
            preview.append("=== DOCUMENTACION GENERADA ===\n\n");
            preview.append("Formato: ").append(comboFormato.getValue()).append("\n");
            if (usarAdapter) {
                preview.append("Patron ADAPTER activado\n");
            }
            preview.append("Total documentos: ").append(documentacionGenerada.cantidadDocumentos()).append("\n\n");

            for (Documento doc : documentacionGenerada.getDocumentos()) {
                preview.append("--- ").append(doc.getTipoDocumento()).append(" ---\n");
                preview.append(doc.getContenido().substring(0, Math.min(200, doc.getContenido().length()))).append("...\n\n");
            }

            txtVistaPrevia.setText(preview.toString());
            btnVisualizar.setDisable(false);

            mostrarExito("Documentacion generada correctamente" +
                    (usarAdapter ? "\n(Usando Patron Adapter)" : ""));

        } catch (SQLException e) {
            mostrarError("Error: " + e.getMessage());
        }
    }

    private void abrirVisualizador() {
        if (documentacionGenerada != null) {
            VisualizarDocumentoDialog dialogo = new VisualizarDocumentoDialog(
                    documentacionGenerada,
                    comboFormato.getValue()
            );
            dialogo.showAndWait();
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
