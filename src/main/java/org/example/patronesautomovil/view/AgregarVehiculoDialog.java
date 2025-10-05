// src/main/java/org/example/patronesautomovil/view/AgregarVehiculoDialog.java
package org.example.patronesautomovil.view;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import org.example.patronesautomovil.controller.VehiculoController;
import org.example.patronesautomovil.model.Automovil;
import org.example.patronesautomovil.model.TipoEnergia;

public class AgregarVehiculoDialog extends Dialog<Boolean> {
    private VehiculoController controller;

    // Campos del formulario
    private ComboBox<TipoEnergia> cbTipoEnergia;
    private TextField txtMarca;
    private TextField txtModelo;
    private TextField txtColor;
    private Spinner<Integer> spnPotencia;
    private Spinner<Double> spnEspacio;
    private Spinner<Double> spnPrecio;
    private Spinner<Integer> spnAño;
    private TextField txtImagenUrl; // NUEVO

    public AgregarVehiculoDialog(VehiculoController controller) {
        this.controller = controller;
        inicializarDialogo();
    }

    private void inicializarDialogo() {
        setTitle("Agregar Nuevo Vehículo");
        setHeaderText("Complete la información del vehículo");
        initModality(Modality.APPLICATION_MODAL);

        // Crear el formulario
        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setPadding(new Insets(20));
        grid.setPrefWidth(550);

        int row = 0;

        // Tipo de Energía
        Label lblTipoEnergia = new Label("Tipo de Energía:");
        lblTipoEnergia.setStyle("-fx-font-weight: bold;");
        cbTipoEnergia = new ComboBox<>();
        cbTipoEnergia.getItems().addAll(TipoEnergia.values());
        cbTipoEnergia.setValue(TipoEnergia.GASOLINA);
        cbTipoEnergia.setMaxWidth(Double.MAX_VALUE);
        grid.add(lblTipoEnergia, 0, row);
        grid.add(cbTipoEnergia, 1, row++);

        // Marca
        Label lblMarca = new Label("Marca:");
        lblMarca.setStyle("-fx-font-weight: bold;");
        txtMarca = new TextField();
        txtMarca.setPromptText("Ej: Toyota, Tesla, Ford...");
        grid.add(lblMarca, 0, row);
        grid.add(txtMarca, 1, row++);

        // Modelo
        Label lblModelo = new Label("Modelo:");
        lblModelo.setStyle("-fx-font-weight: bold;");
        txtModelo = new TextField();
        txtModelo.setPromptText("Ej: Corolla, Model 3, Mustang...");
        grid.add(lblModelo, 0, row);
        grid.add(txtModelo, 1, row++);

        // Año
        Label lblAño = new Label("Año:");
        lblAño.setStyle("-fx-font-weight: bold;");
        spnAño = new Spinner<>(2000, 2026, 2024);
        spnAño.setEditable(true);
        spnAño.setMaxWidth(Double.MAX_VALUE);
        grid.add(lblAño, 0, row);
        grid.add(spnAño, 1, row++);

        // Color
        Label lblColor = new Label("Color:");
        lblColor.setStyle("-fx-font-weight: bold;");
        txtColor = new TextField();
        txtColor.setPromptText("Ej: Rojo, Azul, Negro...");
        grid.add(lblColor, 0, row);
        grid.add(txtColor, 1, row++);

        // Potencia
        Label lblPotencia = new Label("Potencia (CV):");
        lblPotencia.setStyle("-fx-font-weight: bold;");
        spnPotencia = new Spinner<>(50, 1500, 150, 10);
        spnPotencia.setEditable(true);
        spnPotencia.setMaxWidth(Double.MAX_VALUE);
        grid.add(lblPotencia, 0, row);
        grid.add(spnPotencia, 1, row++);

        // Espacio
        Label lblEspacio = new Label("Espacio (m³):");
        lblEspacio.setStyle("-fx-font-weight: bold;");
        spnEspacio = new Spinner<>(1.0, 10.0, 4.0, 0.5);
        spnEspacio.setEditable(true);
        spnEspacio.setMaxWidth(Double.MAX_VALUE);
        grid.add(lblEspacio, 0, row);
        grid.add(spnEspacio, 1, row++);

        // Precio
        Label lblPrecio = new Label("Precio ($):");
        lblPrecio.setStyle("-fx-font-weight: bold;");
        spnPrecio = new Spinner<>(5000.0, 500000.0, 25000.0, 1000.0);
        spnPrecio.setEditable(true);
        spnPrecio.setMaxWidth(Double.MAX_VALUE);
        grid.add(lblPrecio, 0, row);
        grid.add(spnPrecio, 1, row++);

        // URL de Imagen (NUEVO)
        Label lblImagenUrl = new Label("URL de Imagen:");
        lblImagenUrl.setStyle("-fx-font-weight: bold;");
        txtImagenUrl = new TextField();
        txtImagenUrl.setPromptText("https://ejemplo.com/imagen.jpg (opcional)");
        grid.add(lblImagenUrl, 0, row);
        grid.add(txtImagenUrl, 1, row++);

        // Información adicional
        Label lblInfo = new Label("ℹ️ Los valores específicos (batería, tanque, etc.) se asignarán automáticamente según el tipo de energía.");
        lblInfo.setStyle("-fx-font-size: 11px; -fx-text-fill: #7f8c8d; -fx-wrap-text: true;");
        lblInfo.setWrapText(true);
        lblInfo.setMaxWidth(500);
        grid.add(lblInfo, 0, row++, 2, 1);

        getDialogPane().setContent(grid);

        // Botones
        ButtonType btnGuardar = new ButtonType("Guardar", ButtonBar.ButtonData.OK_DONE);
        ButtonType btnCancelar = new ButtonType("Cancelar", ButtonBar.ButtonData.CANCEL_CLOSE);
        getDialogPane().getButtonTypes().addAll(btnGuardar, btnCancelar);

        // Estilizar botones
        Button btnGuardarNode = (Button) getDialogPane().lookupButton(btnGuardar);
        btnGuardarNode.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; " +
                "-fx-font-weight: bold; -fx-padding: 10 20;");

        // Validación y acción del botón Guardar
        btnGuardarNode.setOnAction(e -> {
            if (validarCampos()) {
                guardarVehiculo();
            } else {
                e.consume();
            }
        });

        setResultConverter(dialogButton -> {
            return dialogButton == btnGuardar;
        });
    }

    private boolean validarCampos() {
        StringBuilder errores = new StringBuilder();

        if (txtMarca.getText().trim().isEmpty()) {
            errores.append("- La marca es obligatoria\n");
        }
        if (txtModelo.getText().trim().isEmpty()) {
            errores.append("- El modelo es obligatorio\n");
        }
        if (txtColor.getText().trim().isEmpty()) {
            errores.append("- El color es obligatorio\n");
        }

        if (errores.length() > 0) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Campos incompletos");
            alert.setHeaderText("Por favor complete los siguientes campos:");
            alert.setContentText(errores.toString());
            alert.showAndWait();
            return false;
        }

        return true;
    }

    private void guardarVehiculo() {
        try {
            // Crear el vehículo usando el patrón Abstract Factory
            Automovil nuevoAutomovil = controller.crearAutomovil(
                    cbTipoEnergia.getValue(),
                    txtModelo.getText().trim(),
                    txtColor.getText().trim(),
                    spnPotencia.getValue(),
                    spnEspacio.getValue(),
                    spnPrecio.getValue(),
                    txtMarca.getText().trim(),
                    spnAño.getValue()
            );

            // ⬅️ AGREGAR ESTA LÍNEA para guardar la URL
            nuevoAutomovil.setImagenUrl(txtImagenUrl.getText().trim());

            // Guardar en la base de datos
            boolean guardado = controller.guardarAutomovil(nuevoAutomovil);

            if (guardado) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Éxito");
                alert.setHeaderText(null);
                alert.setContentText("Vehículo agregado correctamente");
                alert.showAndWait();
                close();
            } else {
                throw new Exception("No se pudo guardar en la base de datos");
            }

        } catch (Exception ex) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Error al guardar el vehículo");
            alert.setContentText(ex.getMessage());
            alert.showAndWait();
        }
    }
}