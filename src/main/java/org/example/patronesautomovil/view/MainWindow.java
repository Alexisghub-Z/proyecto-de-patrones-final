// src/main/java/org/example/patronesautomovil/view/MainWindow.java
// VERSIÓN ACTUALIZADA CON TODOS LOS PATRONES INTEGRADOS

package org.example.patronesautomovil.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import org.example.patronesautomovil.controller.*;
import org.example.patronesautomovil.view.factorymethod.*;

public class MainWindow extends Application {
    private VehiculoController vehiculoController;
    private ClienteController clienteController;
    private PedidoController pedidoController;
    private DocumentacionController documentacionController;

    private BorderPane mainLayout;
    private TabPane tabPane;

    @Override
    public void start(Stage primaryStage) {
        try {
            // Inicializar controllers
            vehiculoController = new VehiculoController();
            clienteController = new ClienteController();
            pedidoController = new PedidoController();
            documentacionController = new DocumentacionController();

            // Inicializar plantilla de documentación (Prototype + Singleton)
            documentacionController.inicializarPlantillaDocumentacion();

            // Layout principal
            mainLayout = new BorderPane();
            mainLayout.setStyle("-fx-background-color: #ecf0f1;");

            // Barra superior
            HBox topBar = crearBarraSuperior();
            mainLayout.setTop(topBar);

            // Tabs principales
            tabPane = new TabPane();
            tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

            // Tab 1: Catálogo de Vehículos (Abstract Factory)
            Tab tabVehiculos = new Tab("Vehiculos");
            CatalogoPanel catalogoPanel = new CatalogoPanel(vehiculoController);
            tabVehiculos.setContent(catalogoPanel);

            // Tab 2: Gestión de Clientes (Factory Method)
            Tab tabClientes = new Tab("Clientes");
            GestionClientesPanel clientesPanel = new GestionClientesPanel(clienteController);
            tabClientes.setContent(clientesPanel);

            // Tab 3: Gestión de Pedidos (Factory Method + Builder + Prototype)
            Tab tabPedidos = new Tab("Pedidos");
            GestionPedidosPanel pedidosPanel = new GestionPedidosPanel(pedidoController, clienteController);
            tabPedidos.setContent(pedidosPanel);

            tabPane.getTabs().addAll(tabVehiculos, tabClientes, tabPedidos);
            mainLayout.setCenter(tabPane);

            // Crear la escena
            Scene scene = new Scene(mainLayout, 1400, 800);

            primaryStage.setTitle("Sistema de Venta de Vehiculos - Patrones de Diseño");
            primaryStage.setScene(scene);
            primaryStage.setMaximized(true);
            primaryStage.show();

            // Cargar datos iniciales
            catalogoPanel.cargarVehiculos();

        } catch (Exception e) {
            mostrarError("Error al iniciar la aplicación", e.getMessage());
            e.printStackTrace();
        }
    }

    private HBox crearBarraSuperior() {
        HBox topBar = new HBox(20);
        topBar.setPadding(new Insets(15));
        topBar.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        topBar.setStyle("-fx-background-color: linear-gradient(to right, #2c3e50, #3498db); " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, 2);");

        // Título
        Label titulo = new Label("Sistema de Venta de Vehiculos");
        titulo.setStyle("-fx-text-fill: white; -fx-font-size: 24px; -fx-font-weight: bold;");

        // Espaciador
        Region spacer = new Region();
        HBox.setHgrow(spacer, javafx.scene.layout.Priority.ALWAYS);

        // Info de patrones
        VBox infoPatrones = new VBox(2);
        infoPatrones.setAlignment(javafx.geometry.Pos.CENTER_RIGHT);
        Label lblPatrones = new Label("Patrones Implementados:");
        lblPatrones.setStyle("-fx-text-fill: white; -fx-font-size: 10px;");
        Label lblLista = new Label("Abstract Factory | Factory Method | Builder | Prototype | Singleton");
        lblLista.setStyle("-fx-text-fill: #ecf0f1; -fx-font-size: 11px; -fx-font-weight: bold;");
        infoPatrones.getChildren().addAll(lblPatrones, lblLista);

        topBar.getChildren().addAll(titulo, spacer, infoPatrones);
        return topBar;
    }

    private void mostrarError(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    @Override
    public void stop() {
        try {
            vehiculoController.cerrarConexion();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}