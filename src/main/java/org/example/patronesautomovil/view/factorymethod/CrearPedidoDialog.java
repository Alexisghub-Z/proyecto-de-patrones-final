package org.example.patronesautomovil.view.factorymethod;


import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import org.example.patronesautomovil.controller.ClienteController;
import org.example.patronesautomovil.controller.PedidoController;
import org.example.patronesautomovil.controller.VehiculoController;
import org.example.patronesautomovil.model.factorymethod.*;
import org.example.patronesautomovil.model.Automovil;

import java.sql.SQLException;
import java.util.List;

public class CrearPedidoDialog extends Dialog<Boolean> {
    private Cliente cliente;
    private ClienteController clienteController;
    private PedidoController pedidoController;
    private VehiculoController vehiculoController;

    private ComboBox<VehiculoItem> comboVehiculos;
    private TextField txtImporte;
    private Label lblTipoPago;
    private Label lblLimiteCredito;
    private Label lblInfoValidacion;

    public CrearPedidoDialog(Cliente cliente, ClienteController clienteController) {
        this.cliente = cliente;
        this.clienteController = clienteController;

        try {
            this.pedidoController = new PedidoController();
            this.vehiculoController = new VehiculoController();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        inicializarUI();
    }

    private void inicializarUI() {
        setTitle("Crear Nuevo Pedido");
        setHeaderText("Cliente: " + cliente.getNombreCompleto() + " (" + cliente.getTipoCliente() + ")");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(15);
        grid.setPadding(new Insets(20));

        // Info del cliente
        VBox infoCliente = new VBox(5);
        infoCliente.setStyle("-fx-background-color: #ecf0f1; -fx-padding: 10; -fx-background-radius: 5;");

        lblTipoPago = new Label("Tipo de pago: " + cliente.getTipoCliente());
        lblTipoPago.setStyle("-fx-font-weight: bold;");

        lblLimiteCredito = new Label("Limite disponible: $" + String.format("%,.2f", cliente.getLimiteCredito()));
        lblLimiteCredito.setStyle("-fx-font-size: 12px;");

        infoCliente.getChildren().addAll(lblTipoPago, lblLimiteCredito);

        // Selector de vehículo
        Label lblVehiculo = new Label("Vehiculo:");
        comboVehiculos = new ComboBox<>();
        comboVehiculos.setPrefWidth(300);
        comboVehiculos.setOnAction(e -> actualizarImporte());
        cargarVehiculos();

        // Importe
        Label lblImporte = new Label("Importe:");
        txtImporte = new TextField();
        txtImporte.setPromptText("0.00");
        txtImporte.setEditable(false);
        txtImporte.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        // Info de validación
        lblInfoValidacion = new Label("");
        lblInfoValidacion.setWrapText(true);
        lblInfoValidacion.setPrefWidth(300);
        lblInfoValidacion.setStyle("-fx-font-size: 11px; -fx-text-fill: #7f8c8d;");

        // Layout
        grid.add(infoCliente, 0, 0, 2, 1);
        grid.add(lblVehiculo, 0, 1);
        grid.add(comboVehiculos, 1, 1);
        grid.add(lblImporte, 0, 2);
        grid.add(txtImporte, 1, 2);
        grid.add(lblInfoValidacion, 0, 3, 2, 1);

        getDialogPane().setContent(grid);
        getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        // Validación al hacer clic en OK
        setResultConverter(button -> {
            if (button == ButtonType.OK) {
                return crearPedido();
            }
            return false;
        });

        // Mostrar info inicial
        actualizarInfoValidacion();
    }

    private void cargarVehiculos() {
        try {
            List<Object> vehiculos = vehiculoController.obtenerTodosLosVehiculosMixtos();

            for (Object obj : vehiculos) {
                if (obj instanceof Automovil auto) {
                    VehiculoItem item = new VehiculoItem(
                            auto.getId(),
                            auto.getMarca() + " " + auto.getModelo() + " (" + auto.getAño() + ")",
                            auto.getPrecio()
                    );
                    comboVehiculos.getItems().add(item);
                }
            }

            if (!comboVehiculos.getItems().isEmpty()) {
                comboVehiculos.getSelectionModel().selectFirst();
                actualizarImporte();
            }
        } catch (Exception e) {
            mostrarError("Error al cargar vehiculos: " + e.getMessage());
        }
    }

    private void actualizarImporte() {
        VehiculoItem item = comboVehiculos.getSelectionModel().getSelectedItem();
        if (item != null) {
            txtImporte.setText(String.format("$%,.2f", item.precio));
            actualizarInfoValidacion();
        }
    }

    private void actualizarInfoValidacion() {
        VehiculoItem item = comboVehiculos.getSelectionModel().getSelectedItem();
        if (item == null) return;

        double importe = item.precio;
        StringBuilder info = new StringBuilder();

        if (cliente.getTipoCliente() == TipoCliente.CONTADO) {
            info.append("Pago al contado - Sin intereses");
        } else if (cliente.getTipoCliente() == TipoCliente.CREDITO) {
            if (importe < 10000) {
                info.append("ATENCION: Monto minimo para credito: $10,000");
                lblInfoValidacion.setStyle("-fx-font-size: 11px; -fx-text-fill: #e74c3c; -fx-font-weight: bold;");
            } else if (importe > 80000) {
                info.append("ATENCION: Monto maximo para credito: $80,000");
                lblInfoValidacion.setStyle("-fx-font-size: 11px; -fx-text-fill: #e74c3c; -fx-font-weight: bold;");
            } else if (importe > cliente.getLimiteCredito()) {
                info.append("ATENCION: Excede su limite de credito");
                lblInfoValidacion.setStyle("-fx-font-size: 11px; -fx-text-fill: #e74c3c; -fx-font-weight: bold;");
            } else {
                int cuotas = calcularCuotas(importe);
                double total = importe * Math.pow(1.015, cuotas);
                info.append(String.format("Credito aprobado: %d cuotas | Total: $%,.2f", cuotas, total));
                lblInfoValidacion.setStyle("-fx-font-size: 11px; -fx-text-fill: #27ae60; -fx-font-weight: bold;");
            }
        } else { // EMPRESA
            if (importe > cliente.getLimiteCredito()) {
                info.append("ATENCION: Excede limite corporativo");
                lblInfoValidacion.setStyle("-fx-font-size: 11px; -fx-text-fill: #e74c3c; -fx-font-weight: bold;");
            } else {
                double total = importe * Math.pow(1.008, 24);
                info.append(String.format("Credito corporativo: 24 cuotas | Total: $%,.2f", total));
                lblInfoValidacion.setStyle("-fx-font-size: 11px; -fx-text-fill: #27ae60; -fx-font-weight: bold;");
            }
        }

        lblInfoValidacion.setText(info.toString());
    }

    private int calcularCuotas(double importe) {
        if (importe < 20000) return 12;
        if (importe < 40000) return 24;
        return 36;
    }

    private boolean crearPedido() {
        VehiculoItem item = comboVehiculos.getSelectionModel().getSelectedItem();
        if (item == null) {
            mostrarError("Seleccione un vehiculo");
            return false;
        }

        try {
            // Factory Method en acción: el cliente crea su propio tipo de pedido
            Pedido pedido = pedidoController.crearPedido(cliente, item.id, item.precio);

            if (pedido == null) {
                mostrarError("Pedido rechazado\n" +
                        "Verifique los limites y montos permitidos");
                return false;
            }

            // Guardar en BD
            if (pedidoController.guardarPedido(pedido)) {
                mostrarExito("Pedido creado correctamente\n" +
                        "ID: " + pedido.getId().substring(0, 8) + "\n" +
                        "Estado: " + pedido.getEstado() + "\n" +
                        "Total: $" + String.format("%,.2f", pedido.calcularImporteTotal()));
                return true;
            } else {
                mostrarError("Error al guardar el pedido en la base de datos");
                return false;
            }
        } catch (Exception e) {
            mostrarError("Error al crear pedido: " + e.getMessage());
            return false;
        }
    }

    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void mostrarExito(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Exito");
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    // Clase auxiliar para items del combo
    private static class VehiculoItem {
        String id;
        String nombre;
        double precio;

        VehiculoItem(String id, String nombre, double precio) {
            this.id = id;
            this.nombre = nombre;
            this.precio = precio;
        }

        @Override
        public String toString() {
            return nombre + " - $" + String.format("%,.2f", precio);
        }
    }
}
