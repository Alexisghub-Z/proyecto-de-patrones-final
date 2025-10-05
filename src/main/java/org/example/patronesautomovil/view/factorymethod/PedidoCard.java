package org.example.patronesautomovil.view.factorymethod;


import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import org.example.patronesautomovil.controller.PedidoController;
import org.example.patronesautomovil.controller.ClienteController;
import org.example.patronesautomovil.model.factorymethod.*;
import org.example.patronesautomovil.view.builder.GenerarDocumentacionDialog;

import java.sql.SQLException;
import java.time.format.DateTimeFormatter;

public class PedidoCard extends VBox {
    private Pedido pedido;
    private PedidoController pedidoController;
    private ClienteController clienteController;

    public PedidoCard(Pedido pedido, PedidoController pedidoController, ClienteController clienteController) {
        this.pedido = pedido;
        this.pedidoController = pedidoController;
        this.clienteController = clienteController;
        inicializarUI();
    }

    private void inicializarUI() {
        this.setPrefWidth(320);
        this.setSpacing(10);
        this.setPadding(new Insets(15));
        this.setStyle("-fx-background-color: white; -fx-background-radius: 10; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2);");

        // Estado
        Label lblEstado = new Label(pedido.getEstado().toString());
        lblEstado.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; " +
                "-fx-text-fill: " + pedido.getEstado().getColor() + ";");

        // ID del pedido
        Label lblId = new Label("Pedido: " + pedido.getId().substring(0, 8));
        lblId.setStyle("-fx-font-size: 12px; -fx-text-fill: #7f8c8d;");

        // Tipo de pago
        Label lblTipoPago = new Label(pedido.getTipoPago().toString());
        lblTipoPago.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        // Importe
        Label lblImporte = new Label(String.format("$%,.2f", pedido.calcularImporteTotal()));
        lblImporte.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #27ae60;");

        // Cuotas (si aplica)
        if (pedido.getCuotas() > 1) {
            Label lblCuotas = new Label(pedido.getCuotas() + " cuotas");
            lblCuotas.setStyle("-fx-font-size: 12px; -fx-text-fill: #7f8c8d;");
            this.getChildren().add(lblCuotas);
        }

        // Fecha
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        Label lblFecha = new Label(pedido.getFechaPedido().format(formatter));
        lblFecha.setStyle("-fx-font-size: 12px; -fx-text-fill: #95a5a6;");

        // Botones
        HBox botones = new HBox(10);
        botones.setAlignment(Pos.CENTER);

        Button btnDocumentos = new Button("Generar Docs");
        btnDocumentos.setStyle("-fx-background-color: #9b59b6; -fx-text-fill: white;");
        btnDocumentos.setOnAction(e -> generarDocumentacion());
        btnDocumentos.setDisable(pedido.getEstado() != EstadoPedido.VALIDADO &&
                pedido.getEstado() != EstadoPedido.PAGADO);

        botones.getChildren().add(btnDocumentos);

        this.getChildren().addAll(lblEstado, lblId, lblTipoPago, lblImporte,
                lblFecha, new Separator(), botones);
    }

    private void generarDocumentacion() {
        try {
            Cliente cliente = clienteController.obtenerClientePorId(pedido.getClienteId());
            if (cliente != null) {
                GenerarDocumentacionDialog dialogo = new GenerarDocumentacionDialog(
                        pedido, cliente
                );
                dialogo.showAndWait();
            }
        } catch (SQLException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Error: " + e.getMessage());
            alert.showAndWait();
        }
    }
}