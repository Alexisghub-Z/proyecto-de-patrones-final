package org.example.patronesautomovil.view.factorymethod;


import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import org.example.patronesautomovil.model.factorymethod.Cliente;

public class DetalleClienteDialog extends Dialog<Void> {
    private Cliente cliente;

    public DetalleClienteDialog(Cliente cliente) {
        this.cliente = cliente;
        inicializarUI();
    }

    private void inicializarUI() {
        setTitle("Detalle del Cliente");
        setHeaderText(cliente.getNombreCompleto());

        VBox content = new VBox(15);
        content.setPadding(new Insets(20));

        content.getChildren().addAll(
                crearCampo("Tipo:", cliente.getTipoCliente().toString()),
                crearCampo("Email:", cliente.getEmail()),
                crearCampo("Teléfono:", cliente.getTelefono()),
                crearCampo("Dirección:", cliente.getDireccion()),
                crearCampo("Límite Crédito:", String.format("$%,.2f", cliente.getLimiteCredito())),
                crearCampo("Total Pedidos:", String.valueOf(cliente.getPedidos().size()))
        );

        getDialogPane().setContent(content);
        getDialogPane().getButtonTypes().add(ButtonType.CLOSE);
    }

    private HBox crearCampo(String label, String valor) {
        HBox box = new HBox(10);
        Label lblLabel = new Label(label);
        lblLabel.setStyle("-fx-font-weight: bold; -fx-min-width: 120px;");
        Label lblValor = new Label(valor);
        box.getChildren().addAll(lblLabel, lblValor);
        return box;
    }
}