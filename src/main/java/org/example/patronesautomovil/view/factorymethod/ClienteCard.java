package org.example.patronesautomovil.view.factorymethod;



import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import org.example.patronesautomovil.controller.ClienteController;
import org.example.patronesautomovil.model.factorymethod.Cliente;

public class ClienteCard extends VBox {
    private Cliente cliente;
    private ClienteController controller;

    public ClienteCard(Cliente cliente, ClienteController controller) {
        this.cliente = cliente;
        this.controller = controller;
        inicializarUI();
    }

    private void inicializarUI() {
        this.setPrefWidth(300);
        this.setSpacing(10);
        this.setPadding(new Insets(15));
        this.setStyle("-fx-background-color: white; -fx-background-radius: 10; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2);");

        // Icono y tipo
        Label lblTipo = new Label(cliente.getTipoCliente().toString());
        lblTipo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        // Nombre
        Label lblNombre = new Label(cliente.getNombreCompleto());
        lblNombre.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        // Email
        Label lblEmail = new Label("✉ " + cliente.getEmail());
        lblEmail.setStyle("-fx-font-size: 12px; -fx-text-fill: #7f8c8d;");

        // Teléfono
        Label lblTelefono = new Label("📞 " + cliente.getTelefono());
        lblTelefono.setStyle("-fx-font-size: 12px; -fx-text-fill: #7f8c8d;");

        // Límite de crédito
        Label lblLimite = new Label(String.format("Límite: $%,.2f", cliente.getLimiteCredito()));
        lblLimite.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #27ae60;");

        // Botones
        HBox botones = new HBox(10);
        botones.setAlignment(Pos.CENTER);

        Button btnVer = new Button("Ver");
        btnVer.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");
        btnVer.setOnAction(e -> verDetalles());

        Button btnPedido = new Button("Nuevo Pedido");
        btnPedido.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white;");
        btnPedido.setOnAction(e -> crearPedido());

        botones.getChildren().addAll(btnVer, btnPedido);

        this.getChildren().addAll(lblTipo, lblNombre, lblEmail, lblTelefono, lblLimite, new Separator(), botones);
    }

    private void verDetalles() {
        DetalleClienteDialog dialogo = new DetalleClienteDialog(cliente);
        dialogo.showAndWait();
    }

    private void crearPedido() {
        CrearPedidoDialog dialogo = new CrearPedidoDialog(cliente, controller);
        dialogo.showAndWait();
    }
}