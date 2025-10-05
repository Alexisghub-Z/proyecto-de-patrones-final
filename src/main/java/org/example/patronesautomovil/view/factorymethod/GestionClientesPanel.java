package org.example.patronesautomovil.view.factorymethod;


import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import org.example.patronesautomovil.controller.ClienteController;
import org.example.patronesautomovil.model.factorymethod.*;

import java.sql.SQLException;
import java.util.List;

public class GestionClientesPanel extends VBox {
    private ClienteController controller;
    private FlowPane catalogoClientes;
    private TextField txtBuscar;

    public GestionClientesPanel(ClienteController controller) {
        this.controller = controller;
        inicializarUI();
        cargarClientes();
    }

    private void inicializarUI() {
        this.setSpacing(20);
        this.setPadding(new Insets(20));
        this.setStyle("-fx-background-color: #ecf0f1;");

        // Header
        HBox header = crearHeader();

        // Panel de filtros
        HBox filtros = crearFiltros();

        // Scroll con catálogo de clientes
        ScrollPane scroll = new ScrollPane();
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: transparent;");

        catalogoClientes = new FlowPane();
        catalogoClientes.setHgap(20);
        catalogoClientes.setVgap(20);
        catalogoClientes.setPadding(new Insets(10));
        catalogoClientes.setStyle("-fx-background-color: transparent;");

        scroll.setContent(catalogoClientes);
        VBox.setVgrow(scroll, Priority.ALWAYS);

        this.getChildren().addAll(header, filtros, scroll);
    }

    private HBox crearHeader() {
        HBox header = new HBox(20);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(0, 0, 10, 0));

        Label titulo = new Label("👥 Gestión de Clientes");
        titulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button btnAgregar = new Button("➕ Nuevo Cliente");
        btnAgregar.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; " +
                "-fx-font-size: 14px; -fx-padding: 10 20; -fx-background-radius: 5;");
        btnAgregar.setOnAction(e -> abrirDialogoAgregarCliente());

        Button btnRefrescar = new Button("🔄");
        btnRefrescar.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; " +
                "-fx-font-size: 14px; -fx-padding: 10 15; -fx-background-radius: 5;");
        btnRefrescar.setOnAction(e -> cargarClientes());

        header.getChildren().addAll(titulo, spacer, btnAgregar, btnRefrescar);
        return header;
    }

    private HBox crearFiltros() {
        HBox filtros = new HBox(15);
        filtros.setAlignment(Pos.CENTER_LEFT);
        filtros.setPadding(new Insets(10));
        filtros.setStyle("-fx-background-color: white; -fx-background-radius: 8;");

        txtBuscar = new TextField();
        txtBuscar.setPromptText("🔍 Buscar por nombre o email...");
        txtBuscar.setPrefWidth(300);
        txtBuscar.setOnKeyReleased(e -> buscarClientes());

        ComboBox<String> comboTipo = new ComboBox<>();
        comboTipo.getItems().addAll("Todos", "Contado", "Crédito", "Empresa");
        comboTipo.setValue("Todos");
        comboTipo.setOnAction(e -> filtrarPorTipo(comboTipo.getValue()));

        filtros.getChildren().addAll(new Label("Buscar:"), txtBuscar,
                new Label("Tipo:"), comboTipo);
        return filtros;
    }

    public void cargarClientes() {
        catalogoClientes.getChildren().clear();

        try {
            List<Cliente> clientes = controller.obtenerTodosLosClientes();

            if (clientes.isEmpty()) {
                Label lblVacio = new Label("No hay clientes registrados");
                lblVacio.setStyle("-fx-font-size: 16px; -fx-text-fill: #95a5a6;");
                catalogoClientes.getChildren().add(lblVacio);
            } else {
                for (Cliente cliente : clientes) {
                    ClienteCard card = new ClienteCard(cliente, controller);
                    catalogoClientes.getChildren().add(card);
                }
            }
        } catch (SQLException e) {
            mostrarError("Error al cargar clientes", e.getMessage());
        }
    }

    private void buscarClientes() {
        String texto = txtBuscar.getText().trim();

        if (texto.isEmpty()) {
            cargarClientes();
            return;
        }

        catalogoClientes.getChildren().clear();

        try {
            List<Cliente> clientes = controller.buscarPorNombreOEmail(texto);

            for (Cliente cliente : clientes) {
                ClienteCard card = new ClienteCard(cliente, controller);
                catalogoClientes.getChildren().add(card);
            }
        } catch (SQLException e) {
            mostrarError("Error en la búsqueda", e.getMessage());
        }
    }

    private void filtrarPorTipo(String tipo) {
        if ("Todos".equals(tipo)) {
            cargarClientes();
            return;
        }

        catalogoClientes.getChildren().clear();

        try {
            TipoCliente tipoCliente = switch (tipo) {
                case "Contado" -> TipoCliente.CONTADO;
                case "Crédito" -> TipoCliente.CREDITO;
                case "Empresa" -> TipoCliente.EMPRESA;
                default -> null;
            };

            if (tipoCliente != null) {
                List<Cliente> clientes = controller.buscarPorTipo(tipoCliente);

                for (Cliente cliente : clientes) {
                    ClienteCard card = new ClienteCard(cliente, controller);
                    catalogoClientes.getChildren().add(card);
                }
            }
        } catch (SQLException e) {
            mostrarError("Error al filtrar", e.getMessage());
        }
    }

    private void abrirDialogoAgregarCliente() {
        AgregarClienteDialog dialogo = new AgregarClienteDialog(controller);
        dialogo.showAndWait().ifPresent(resultado -> {
            if (resultado) {
                cargarClientes();
            }
        });
    }

    private void mostrarError(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}