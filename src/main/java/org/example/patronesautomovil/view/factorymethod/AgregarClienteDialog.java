package org.example.patronesautomovil.view.factorymethod;



import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import org.example.patronesautomovil.controller.ClienteController;
import org.example.patronesautomovil.model.factorymethod.*;

import java.sql.SQLException;

public class AgregarClienteDialog extends Dialog<Boolean> {
    private ClienteController controller;
    private TextField txtNombre, txtApellido, txtEmail, txtTelefono, txtDireccion, txtLimite;
    private ComboBox<TipoCliente> comboTipo;

    public AgregarClienteDialog(ClienteController controller) {
        this.controller = controller;
        inicializarUI();
    }

    private void inicializarUI() {
        setTitle("Agregar Nuevo Cliente");
        setHeaderText("Complete la información del cliente");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));

        // Tipo de cliente
        comboTipo = new ComboBox<>();
        comboTipo.getItems().addAll(TipoCliente.values());
        comboTipo.setValue(TipoCliente.CONTADO);
        comboTipo.setOnAction(e -> actualizarCampoLimite());

        txtNombre = new TextField();
        txtApellido = new TextField();
        txtEmail = new TextField();
        txtTelefono = new TextField();
        txtDireccion = new TextField();
        txtDireccion.setPrefWidth(2);
        txtLimite = new TextField("0");
        txtLimite.setDisable(true);

        grid.add(new Label("Tipo:"), 0, 0);
        grid.add(comboTipo, 1, 0);
        grid.add(new Label("Nombre:"), 0, 1);
        grid.add(txtNombre, 1, 1);
        grid.add(new Label("Apellido:"), 0, 2);
        grid.add(txtApellido, 1, 2);
        grid.add(new Label("Email:"), 0, 3);
        grid.add(txtEmail, 1, 3);
        grid.add(new Label("Teléfono:"), 0, 4);
        grid.add(txtTelefono, 1, 4);
        grid.add(new Label("Dirección:"), 0, 5);
        grid.add(txtDireccion, 1, 5);
        grid.add(new Label("Límite Crédito:"), 0, 6);
        grid.add(txtLimite, 1, 6);

        getDialogPane().setContent(grid);
        getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        setResultConverter(button -> {
            if (button == ButtonType.OK) {
                return guardarCliente();
            }
            return false;
        });
    }

    private void actualizarCampoLimite() {
        TipoCliente tipo = comboTipo.getValue();
        txtLimite.setDisable(tipo == TipoCliente.CONTADO);
        if (tipo == TipoCliente.CONTADO) {
            txtLimite.setText("0");
        }
    }

    private boolean guardarCliente() {
        try {
            String nombre = txtNombre.getText().trim();
            String apellido = txtApellido.getText().trim();
            String email = txtEmail.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String direccion = txtDireccion.getText().trim();
            double limite = Double.parseDouble(txtLimite.getText());

            if (nombre.isEmpty() || apellido.isEmpty() || email.isEmpty()) {
                mostrarError("Complete todos los campos obligatorios");
                return false;
            }

            // Factory Method: crear cliente según tipo
            Cliente cliente = controller.crearCliente(
                    comboTipo.getValue(), nombre, apellido, email, telefono, direccion, limite
            );

            if (controller.guardarCliente(cliente)) {
                mostrarExito("Cliente agregado correctamente");
                return true;
            }
        } catch (NumberFormatException e) {
            mostrarError("El límite de crédito debe ser un número válido");
        } catch (SQLException e) {
            mostrarError("Error al guardar: " + e.getMessage());
        }
        return false;
    }

    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void mostrarExito(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}