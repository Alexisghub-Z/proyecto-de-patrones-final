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
import java.util.List;

public class GestionPedidosPanel extends VBox {
    private PedidoController pedidoController;
    private ClienteController clienteController;
    private FlowPane catalogoPedidos;

    public GestionPedidosPanel(PedidoController pedidoController, ClienteController clienteController) {
        this.pedidoController = pedidoController;
        this.clienteController = clienteController;
        inicializarUI();
        cargarPedidos();
    }

    private void inicializarUI() {
        this.setSpacing(20);
        this.setPadding(new Insets(20));
        this.setStyle("-fx-background-color: #ecf0f1;");

        // Header
        HBox header = crearHeader();

        // Scroll con catálogo
        ScrollPane scroll = new ScrollPane();
        scroll.setFitToWidth(true);

        catalogoPedidos = new FlowPane();
        catalogoPedidos.setHgap(20);
        catalogoPedidos.setVgap(20);
        catalogoPedidos.setPadding(new Insets(10));

        scroll.setContent(catalogoPedidos);
        VBox.setVgrow(scroll, Priority.ALWAYS);

        this.getChildren().addAll(header, scroll);
    }

    private HBox crearHeader() {
        HBox header = new HBox(20);
        header.setAlignment(Pos.CENTER_LEFT);

        Label titulo = new Label("📦 Gestión de Pedidos");
        titulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button btnRefrescar = new Button("🔄 Refrescar");
        btnRefrescar.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; " +
                "-fx-font-size: 14px; -fx-padding: 10 20;");
        btnRefrescar.setOnAction(e -> cargarPedidos());

        header.getChildren().addAll(titulo, spacer, btnRefrescar);
        return header;
    }

    public void cargarPedidos() {
        catalogoPedidos.getChildren().clear();

        try {
            List<Pedido> pedidos = pedidoController.obtenerTodosLosPedidos();

            if (pedidos.isEmpty()) {
                Label lblVacio = new Label("No hay pedidos registrados");
                lblVacio.setStyle("-fx-font-size: 16px; -fx-text-fill: #95a5a6;");
                catalogoPedidos.getChildren().add(lblVacio);
            } else {
                for (Pedido pedido : pedidos) {
                    PedidoCard card = new PedidoCard(pedido, pedidoController, clienteController);
                    catalogoPedidos.getChildren().add(card);
                }
            }
        } catch (SQLException e) {
            mostrarError("Error al cargar pedidos", e.getMessage());
        }
    }

    private void mostrarError(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}