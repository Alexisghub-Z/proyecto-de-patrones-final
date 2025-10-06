// src/main/java/org/example/patronesautomovil/view/composite/AgregarVehiculoAFlotaDialog.java
package org.example.patronesautomovil.view.composite;

import org.example.patronesautomovil.view.composite.GestionFlotasPanel;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import org.example.patronesautomovil.controller.VehiculoController;
import org.example.patronesautomovil.model.Automovil;
import org.example.patronesautomovil.model.composite.ComponenteFlota;
import org.example.patronesautomovil.model.composite.GrupoFlota;
import org.example.patronesautomovil.model.factorymethod.ClienteEmpresa;
import org.example.patronesautomovil.model.EstadoVehiculo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AgregarVehiculoAFlotaDialog extends Dialog<Map<String, String>> {
    private ComboBox<Automovil> cmbVehiculos;
    private TextField txtNombre;
    private Label lblPadre;
    private Label lblDetallesVehiculo;

    private ClienteEmpresa empresa;
    private VehiculoController vehiculoController;
    private TreeItem<ComponenteFlota> padreSeleccionado;

    public AgregarVehiculoAFlotaDialog(ClienteEmpresa empresa,
                                       VehiculoController vehiculoController,
                                       TreeItem<ComponenteFlota> padreSeleccionado) {
        this.empresa = empresa;
        this.vehiculoController = vehiculoController;
        this.padreSeleccionado = padreSeleccionado;

        inicializarDialogo();
        cargarVehiculosDisponibles();
    }

    private void inicializarDialogo() {
        setTitle("Agregar Vehículo a la Flota");
        setHeaderText("Seleccione un vehículo para agregar a la flota");

        VBox contenedor = new VBox(20);
        contenedor.setPadding(new Insets(20));
        contenedor.setPrefWidth(500);

        // Info de la empresa
        Label lblEmpresa = new Label("Empresa: " + empresa.getNombreCompleto());
        lblEmpresa.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #3498db;");

        // Grid de campos
        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setPadding(new Insets(15));
        grid.setStyle("-fx-background-color: #f8f9fa; -fx-background-radius: 10;");

        // Selector de vehículo
        Label lblVehiculoLabel = new Label("Vehículo:");
        lblVehiculoLabel.setStyle("-fx-font-weight: bold;");

        cmbVehiculos = new ComboBox<>();
        cmbVehiculos.setPromptText("Seleccione un vehículo disponible...");
        cmbVehiculos.setPrefWidth(350);
        cmbVehiculos.setOnAction(e -> actualizarDetallesVehiculo());

        grid.add(lblVehiculoLabel, 0, 0);
        grid.add(cmbVehiculos, 1, 0);

        // Nombre en la flota
        Label lblNombreLabel = new Label("Nombre en Flota:");
        lblNombreLabel.setStyle("-fx-font-weight: bold;");

        txtNombre = new TextField();
        txtNombre.setPromptText("Ej: Auto Gerente, Camioneta Reparto 1...");
        txtNombre.setPrefWidth(350);

        grid.add(lblNombreLabel, 0, 1);
        grid.add(txtNombre, 1, 1);

        // Padre
        Label lblPadreLabel = new Label("Ubicación:");
        lblPadreLabel.setStyle("-fx-font-weight: bold;");

        String textoPadre;
        if (padreSeleccionado != null && padreSeleccionado.getValue() instanceof GrupoFlota grupo) {
            textoPadre = grupo.getNombre();
        } else {
            textoPadre = "Raíz de la flota";
        }

        lblPadre = new Label(textoPadre);
        lblPadre.setStyle("-fx-text-fill: #7f8c8d;");

        grid.add(lblPadreLabel, 0, 2);
        grid.add(lblPadre, 1, 2);

        // Detalles del vehículo seleccionado
        lblDetallesVehiculo = new Label("Seleccione un vehículo para ver sus detalles");
        lblDetallesVehiculo.setStyle("-fx-font-size: 12px; -fx-text-fill: #7f8c8d; " +
                "-fx-background-color: #fff3e0; -fx-padding: 15; " +
                "-fx-background-radius: 8;");
        lblDetallesVehiculo.setWrapText(true);

        contenedor.getChildren().addAll(lblEmpresa, grid, lblDetallesVehiculo);

        getDialogPane().setContent(contenedor);

        ButtonType btnAgregar = new ButtonType("Agregar", ButtonBar.ButtonData.OK_DONE);
        getDialogPane().getButtonTypes().addAll(btnAgregar, ButtonType.CANCEL);

        // Validación
        Button botonAgregar = (Button) getDialogPane().lookupButton(btnAgregar);
        botonAgregar.setDisable(true);

        cmbVehiculos.valueProperty().addListener((obs, oldVal, newVal) -> {
            botonAgregar.setDisable(newVal == null || txtNombre.getText().trim().isEmpty());
            if (newVal != null && txtNombre.getText().trim().isEmpty()) {
                txtNombre.setText(newVal.getMarca() + " " + newVal.getModelo());
            }
        });

        txtNombre.textProperty().addListener((obs, oldVal, newVal) -> {
            botonAgregar.setDisable(newVal.trim().isEmpty() || cmbVehiculos.getValue() == null);
        });

        // Resultado
        setResultConverter(dialogButton -> {
            if (dialogButton == btnAgregar) {
                Automovil vehiculo = cmbVehiculos.getValue();
                if (vehiculo == null) return null;

                Map<String, String> resultado = new HashMap<>();
                resultado.put("nombre", txtNombre.getText().trim());
                resultado.put("vehiculoId", vehiculo.getId());
                resultado.put("marca", vehiculo.getMarca());
                resultado.put("modelo", vehiculo.getModelo());
                resultado.put("año", String.valueOf(vehiculo.getAño()));
                resultado.put("precio", String.valueOf(vehiculo.getPrecio()));

                if (padreSeleccionado != null && padreSeleccionado.getValue() instanceof GrupoFlota grupo) {
                    resultado.put("padreId", grupo.getId());
                } else {
                    resultado.put("padreId", null);
                }

                return resultado;
            }
            return null;
        });
    }

    private void cargarVehiculosDisponibles() {
        try {
            List<Automovil> vehiculos = vehiculoController.obtenerTodosLosVehiculos();

            cmbVehiculos.getItems().clear();

            for (Automovil vehiculo : vehiculos) {
                if (vehiculo.getEstado() == EstadoVehiculo.DISPONIBLE) {
                    cmbVehiculos.getItems().add(vehiculo);
                }
            }

        } catch (Exception e) {
            mostrarError("Error al cargar vehículos", e.getMessage());
        }
    }

    private void actualizarDetallesVehiculo() {
        Automovil vehiculo = cmbVehiculos.getValue();

        if (vehiculo == null) {
            lblDetallesVehiculo.setText("Seleccione un vehículo para ver sus detalles");
            return;
        }

        String detalles = String.format(
                "%s %s %d\n" +
                        "Tipo: %s\n" +
                        "Color: %s | Potencia: %d CV\n" +
                        "Precio: $%,.2f\n" +
                        "Estado: %s",
                vehiculo.getMarca(),
                vehiculo.getModelo(),
                vehiculo.getAño(),
                vehiculo.getTipoEnergia().getDescripcion(),
                vehiculo.getColor(),
                vehiculo.getPotencia(),
                vehiculo.getPrecio(),
                vehiculo.getEstado().getDescripcion()
        );

        lblDetallesVehiculo.setText(detalles);
    }

    private void mostrarError(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}