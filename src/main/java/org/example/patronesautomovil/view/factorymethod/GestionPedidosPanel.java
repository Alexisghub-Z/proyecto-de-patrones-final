package org.example.patronesautomovil.view.factorymethod;


import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import org.example.patronesautomovil.controller.PedidoController;
import org.example.patronesautomovil.controller.ClienteController;
import org.example.patronesautomovil.model.factorymethod.*;
import org.example.patronesautomovil.view.factorymethod.CrearPedidoDialog;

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

        HBox header = crearHeader();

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

        Label titulo = new Label("Gestion de Pedidos");
        titulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button btnNuevoPedido = new Button("+ Crear Pedido");
        btnNuevoPedido.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; " +
                "-fx-font-size: 14px; -fx-font-weight: bold; -fx-padding: 10 20; " +
                "-fx-background-radius: 5; -fx-cursor: hand;");
        btnNuevoPedido.setOnMouseEntered(e -> btnNuevoPedido.setOpacity(0.8));
        btnNuevoPedido.setOnMouseExited(e -> btnNuevoPedido.setOpacity(1.0));
        btnNuevoPedido.setOnAction(e -> abrirDialogoCrearPedido());

        Button btnRefrescar = new Button("🔄 Refrescar");
        btnRefrescar.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; " +
                "-fx-font-size: 14px; -fx-padding: 10 20; -fx-background-radius: 5; -fx-cursor: hand;");
        btnRefrescar.setOnMouseEntered(e -> btnRefrescar.setOpacity(0.8));
        btnRefrescar.setOnMouseExited(e -> btnRefrescar.setOpacity(1.0));
        btnRefrescar.setOnAction(e -> cargarPedidos());

// AGREGAR btnNuevoPedido aquí
        header.getChildren().addAll(titulo, spacer, btnNuevoPedido, btnRefrescar);
        return header;
    }

    private void abrirDialogoCrearPedido() {
        try {
            // Obtener lista de clientes
            List<Cliente> clientes = clienteController.obtenerTodosLosClientes();

            if (clientes.isEmpty()) {
                mostrarError("Sin clientes", "Debe registrar clientes antes de crear pedidos");
                return;
            }

            // Abrir diálogo de selección de cliente
            ChoiceDialog<Cliente> dialogoCliente = new ChoiceDialog<>(clientes.get(0), clientes);
            dialogoCliente.setTitle("Crear Nuevo Pedido");
            dialogoCliente.setHeaderText("Seleccione el cliente");
            dialogoCliente.setContentText("Cliente:");

            dialogoCliente.getDialogPane().lookupButton(ButtonType.OK).setStyle(
                    "-fx-background-color: #27ae60; -fx-text-fill: white;");

            dialogoCliente.showAndWait().ifPresent(cliente -> {
                // AQUÍ ESTÁ LA CORRECCIÓN
                CrearPedidoDialog dialogo = new CrearPedidoDialog(cliente, clienteController);
                dialogo.showAndWait().ifPresent(resultado -> {
                    if (resultado) {
                        cargarPedidos();
                    }
                });
            });

        } catch (SQLException e) {
            mostrarError("Error", "No se pudieron cargar los clientes: " + e.getMessage());
        }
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